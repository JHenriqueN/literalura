package literalura.repository;

import literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    Optionall<Autor> findByNome(String nome);

    @Query("SELECT a FROM Autor a LEFT JOIN FETCH a.livros WHERE (a.anoFalecimento IS NULL OR a.anoFalecimento > :ano) AND a.anoNascimento <= :ano")
    List<Autor> findAutoresVivosEmAnoComLivros(@Param("ano")int ano);

    @Query("SELECT a FROM Autor a LEFT JOIN FETCH a.livros")
    List<Autor> findAllConLivros();


}
