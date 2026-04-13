package es.csic.urici.articulosportal.controller;

import es.csic.urici.articulosportal.model.Articulo;
import es.csic.urici.articulosportal.repository.ArticuloRepository;
import es.csic.urici.articulosportal.solr.ArticuloBusqueda;
import es.csic.urici.articulosportal.solr.SolrService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

   private final ArticuloRepository articuloRepository;
    private final SolrService solrService;

    public HomeController(ArticuloRepository articuloRepository,
                          SolrService solrService) {
        this.articuloRepository = articuloRepository;
        this.solrService = solrService;
    }
    @GetMapping("/")
    public String home() {
        return "index";
    }


    @GetMapping("/buscar")
    public String buscar(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "sort", required = false) String sort,
            @RequestParam(name = "oa", required = false) String oa,
            Model model) {

        String consulta = (query == null || query.isBlank()) ? "*:*" : query.trim();

        List<ArticuloBusqueda> resultados =
                solrService.buscarPorTexto(consulta,sort,oa);

        model.addAttribute("query", query);
        model.addAttribute("sort", sort);
        model.addAttribute("oa", oa);
        model.addAttribute("resultados", resultados);
        return "resultados";
    }

    @GetMapping("/articulo")
    public String verArticulo(@RequestParam(name="doi") String doi, Model model) {
        Articulo articulo= articuloRepository.findByDoi(doi).orElse(null);
        model.addAttribute("articulo", articulo);
        return "articulo";
    }

}
