package literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JasonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RespostaLivroDTO {

    @JsonProperty("results")
    private List<LivtoDTO> livros;

    public List<LivtoDTO> getLivros() {
        return livros;
    }

    public void setLivros(List<LivtoDTO> livros) {
        this.livros = livros;
    }
}
