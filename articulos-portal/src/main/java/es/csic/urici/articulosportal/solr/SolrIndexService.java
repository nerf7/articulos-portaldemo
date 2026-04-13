package es.csic.urici.articulosportal.solr;

import es.csic.urici.articulosportal.model.Articulo;
import es.csic.urici.articulosportal.repository.ArticuloRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SolrIndexService {

    private final ArticuloRepository articuloRepository;
    private final SolrService solrService;

    public SolrIndexService(ArticuloRepository articuloRepository,SolrService solrService) {
        this.articuloRepository = articuloRepository;
        this.solrService = solrService;
    }

    @Transactional(readOnly = true)
    public void reindexarTodos() {
        List<Articulo> lista = articuloRepository.findAll();
        for (Articulo articulo : lista) {
            solrService.indexArticulo(articulo);
        }
    }
}
