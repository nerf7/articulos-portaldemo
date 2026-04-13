package es.csic.urici.articulosportal.controller;

import es.csic.urici.articulosportal.solr.SolrIndexService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SolrAdminController {

    private final SolrIndexService solrIndexService;

    public SolrAdminController(SolrIndexService solrIndexService) {
        this.solrIndexService = solrIndexService;
    }

    @PostMapping("/admin/reindexar")
    @ResponseBody
    public String reindexar() {
        solrIndexService.reindexarTodos();
        return "Reindexación completa";
    }
}