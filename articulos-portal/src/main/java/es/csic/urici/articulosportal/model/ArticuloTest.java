package es.csic.urici.articulosportal.model;

public class ArticuloTest

{
    private String titulo;
    private String autores;
    private int anio;
    private String tipoDocumento;

    public ArticuloTest(String titulo, String autores, int anio, String tipoDocumento) {
        this.titulo = titulo;
        this.autores = autores;
        this.anio = anio;
        this.tipoDocumento = tipoDocumento;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutores() {
        return autores;
    }

    public int getAnio() {
        return anio;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }
}
