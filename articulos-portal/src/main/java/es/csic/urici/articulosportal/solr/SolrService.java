package es.csic.urici.articulosportal.solr;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import es.csic.urici.articulosportal.model.Articulo;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import java.util.Map;

@Service
public class SolrService {
    private static final String SOLR_UPDATE_URL =
            "http://localhost:8983/solr/articulos/update?commit=true";

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public SolrService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public void indexArticulo(Articulo articulo) {
        try {
            Map<String, Object> doc = Map.of(
                    "id", articulo.getId() != null ? articulo.getId().toString() : articulo.getDoi(),
                    "doi", articulo.getDoi(),
                    "titulo", articulo.getTitulo(),
                    "autores", articulo.getAutores(),
                    "resumen", articulo.getResumen(),
                    "textoCompleto", articulo.getTextoCompleto(),
                    "anio", articulo.getAnio(),
                    "tipoDocumento", articulo.getTipoDocumento(),
                    "centroCSIC", articulo.getCentroCSIC(),
                    "accesoAbierto", articulo.getAccesoAbierto()
            );

            String json = objectMapper.writeValueAsString(new Object[]{doc});

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> entity = new HttpEntity<>(json, headers);
            restTemplate.postForObject(SOLR_UPDATE_URL, entity, String.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializando documento para Solr", e);
        }
    }

    public List<ArticuloBusqueda> buscarPorTexto(String query, String sort, String oa) {
        if (query != null) {
            query = query.trim();
        }

        StringBuilder url = new StringBuilder();
        if ("*:*".equals(query)) {
            url.append("http://localhost:8983/solr/articulos/select")
                    .append("?q=*:*")
                    .append("&rows=50")
                    .append("&wt=json");
        } else {
            url.append("http://localhost:8983/solr/articulos/select")
                    .append("?q=").append(URLEncoder.encode(query, StandardCharsets.UTF_8))
                    .append("&defType=edismax")
                    .append("&qf=titulo^3 resumen^2 textoCompleto^1 autores^1")
                    .append("&rows=50")
                    .append("&wt=json");
        }
        if ("true".equalsIgnoreCase(oa) || "false".equalsIgnoreCase(oa)) {
            url.append("&fq=")
                    .append(URLEncoder.encode("accesoAbierto:" + oa.toLowerCase(), StandardCharsets.UTF_8));
        }

        if (sort != null && !sort.isBlank()) {
            url.append("&sort=").append(URLEncoder.encode(sort, StandardCharsets.UTF_8));
        }


        @SuppressWarnings("unchecked")
        Map<String, Object> respuesta = restTemplate.getForObject(url.toString(), Map.class);
        System.out.println("URL -> " + url);
        System.out.println("respuesta keys -> " + respuesta.keySet());

        Map<String, Object> response = (Map<String, Object>) respuesta.get("response");
        System.out.println("numFound -> " + response.get("numFound"));

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> docs = (List<Map<String, Object>>) response.get("docs");
        System.out.println("docs size -> " + docs.size());

        List<ArticuloBusqueda> resultados = new ArrayList<>();
        for (Map<String, Object> doc : docs) {
            ArticuloBusqueda a = new ArticuloBusqueda();
            a.setDoi(getStringField(doc, "doi"));
            a.setTitulo(getStringField(doc, "titulo"));
            a.setAutores(getStringField(doc, "autores"));
            a.setResumen(getStringField(doc, "resumen"));
            a.setCentroCSIC(getStringField(doc, "centroCSIC"));
            a.setTipoDocumento(getStringField(doc, "tipoDocumento"));

            Object acceso = doc.get("accesoAbierto");
            if (acceso instanceof Boolean b) {
                a.setAccesoAbierto(b);
            } else if (acceso instanceof List<?> list && !list.isEmpty() && list.getFirst() instanceof Boolean b) {
                a.setAccesoAbierto(b);
            }

            Object anioObj = doc.get("anio");
            if (anioObj instanceof Number n) {
                a.setAnio(n.intValue());
            } else if (anioObj instanceof List<?> list && !list.isEmpty() && list.getFirst() instanceof Number n) {
                a.setAnio(n.intValue());
            }
            resultados.add(a);
        }

        return resultados;
    }

    private String getStringField(Map<String, Object> doc, String fieldName) {
        Object value = doc.get(fieldName);
        if (value == null) {
            return null;
        }
        if (value instanceof String) {
            return (String) value;
        }
        if (value instanceof java.util.List<?> list && !list.isEmpty()) {
            Object first = list.get(0);
            return first != null ? first.toString() : null;
        }
        return value.toString();
    }
}
