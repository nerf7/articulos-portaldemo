package es.csic.urici.articulosportal.solr;

public class ArticuloBusqueda {

    private String doi;
    private String titulo;
    private String autores;
    private Integer anio;
    private String tipoDocumento;
    private String centroCSIC;
    private Boolean accesoAbierto;
    private String resumen;

    public String getDoi() {
        return doi;
    }

    public void setDoi(String doi) {
        this.doi = doi;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public Boolean getAccesoAbierto() {
        return accesoAbierto;
    }

    public void setAccesoAbierto(Boolean accesoAbierto) {
        this.accesoAbierto = accesoAbierto;
    }

    public String getCentroCSIC() {
        return centroCSIC;
    }

    public void setCentroCSIC(String centroCSIC) {
        this.centroCSIC = centroCSIC;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutores() {
        return autores;
    }

    public void setAutores(String autores) {
        this.autores = autores;
    }


}
