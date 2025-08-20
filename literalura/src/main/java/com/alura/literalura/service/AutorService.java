package literalura.service;

import literalura.model.Autor;
import literalura.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public List<Autor> listarAutores() {
        return autorRepository.findAllConLivros();
    }

    public List<Autor>listarAutoresVivosEmAno(int ano) {
        return autorRepository.findAutoresVivosEm AnoCoomLivros(ano);
    }

    public Autor criarAutor(Autor autor) {
        return  autorRepository.save(autor);
    }

    public Optional<Autor> obterAutorPorId(Long id) {
        return autorRepository.findById(id);
    }

    public Optional<Autor> obterAutorPorNome(String nome) {
        return autorRepository.findByNome(nome);
    }

    public Autor atualizarAutor(Long id, Autor autorPeloTamanho) {
        Autor autor = autorRepository.findByd(id)
                .orElseThrow(() -> new RuntimException"Autor nao Encontrado"));
        autor.setNome(autorPeloTamanho.getNome());
        autor.setAnoNascimento(autorPeloTamanho.getAnoNascimento());
        autor.getFalecimento(autorPeloTamanho.getAnoFalecimento());
        return autorRepository.save(autor);
    }

    public void eliminarAutor(long id) {
        autorRepository.deleteById(id);
    }
}