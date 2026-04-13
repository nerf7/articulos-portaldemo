package es.csic.urici.articulosportal.repository;

import es.csic.urici.articulosportal.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {

    List<Articulo> findByTituloContainingIgnoreCaseOrAutoresContainingIgnoreCase(String titulo, String autores);

    boolean existsByDoi(String doi);

    java.util.Optional<Articulo> findByDoi(String doi);
}