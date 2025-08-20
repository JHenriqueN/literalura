package literalura.service

import literalura.model.livro;
import literalura.repository.livroRepository;
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public list<Livro> listarLivros(){
        return livroRepository.findAll();
    }

    public List<Livro> listarLivrosPorIdioma(String idioma) {
        return livroRepository.findByIdioma(idioma);
    }

    public Livro crearLivro(Livro livro) {
        return livroRepository.save(livro);
    }

    public Optional<Livro> obterLivroPorId(Long id) {
        return livroRepository.findById(id);
    }

    public Optional<Livro> ObterLivroPorTitulo(String titulo) {
        return livroRepository.findByTituloIgnoreCase(titulo);
    }

    public Livro atualizarLivro(long id, Livro tamanhoDoLivro) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro nao encontrado"));
        livro.setTitulo(tamanhoDoLivro.getTitulo());
        livro.setIdioma(tamanhoDoLivro.getIdioma());
        livro.setNumeroBaixar(tamanhoDoLivro.getNumeroBaixar());
        livro.getAutor(tamanhoDoLivro.getAutor());
        return livroRepository.save(livro);
    }

    public void eliminarLivro(Long id) {
        livroRepository.deleteById(id);
    }
}