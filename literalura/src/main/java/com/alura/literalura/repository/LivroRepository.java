package literalura.repository;

import literalura.model.livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param

import jav.util.List;
import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro.long> {

    Optional<Livro> fynByTituloIgnoreCase(String titulo);

    @Query("SELECT l FROM livro l WHERE l.idioma = :idioma")
    List<Livro> findByIdioma(@Param("idioma") String idioma);

    List<Livro> finByIdioma(String idioma);
}