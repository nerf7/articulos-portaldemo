package es.csic.urici.articulosportal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "articulos")
public class Articulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 200)
    private String doi;

    @Column(nullable = false, length = 500)
    private String titulo;

    @Column(length = 1000)
    private String autores;

    @Column(length = 3000)
    private String resumen;

    private Integer anio;

    @Column(length = 50)
    private String tipoDocumento;

    @Column(length = 200)
    private String centroCSIC;

    private Boolean accesoAbierto;

    public String getTextoCompleto() {
        return textoCompleto;
    }

    public void setTextoCompleto(String textoCompleto) {
        this.textoCompleto = textoCompleto;
    }

    @Column(columnDefinition = "TEXT")
    private String textoCompleto;

    protected Articulo() {
    }

    public Articulo(String doi,
                    String titulo,
                    String autores,
                    String resumen,
                    String textoCompleto,
                    Integer anio,
                    String tipoDocumento,
                    String centroCSIC,
                    Boolean accesoAbierto) {
        this.doi = doi;
        this.titulo = titulo;
        this.autores = autores;
        this.resumen = resumen;
        this.textoCompleto = textoCompleto;
        this.anio = anio;
        this.tipoDocumento = tipoDocumento;
        this.centroCSIC = centroCSIC;
        this.accesoAbierto = accesoAbierto;

    }

    public Long getId() {
        return id;
    }

    public String getDoi() {
        return doi;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutores() {
        return autores;
    }

    public String getResumen() {
        return resumen;
    }

    public Integer getAnio() {
        return anio;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public String getCentroCSIC() {
        return centroCSIC;
    }

    public Boolean getAccesoAbierto() {
        return accesoAbierto;
    }

    public void setDoi(String doi) {
        this.doi = doi;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutores(String autores) {
        this.autores = autores;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public void setCentroCSIC(String centroCSIC) {
        this.centroCSIC = centroCSIC;
    }

    public void setAccesoAbierto(Boolean accesoAbierto) {
        this.accesoAbierto = accesoAbierto;
    }
}
