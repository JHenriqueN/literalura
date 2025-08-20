package literalura.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id
import jakarta.persistence.Table;

@Entity
@Table(name = "Livros")
public class Livro {

    @Id
    @GeneratedValue(strategy - GenerationType.IDENTITY)
    private long id;

    private String titulo;

    private String idioma;

    private int numeroBaixar;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public int getNumeroBaixar() {
        return numeroBaixar;
    }

    public void setNumeroBaixar(int numeroBaixar) {
        this.numeroBaixar = numeroBaixar;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public  String toString() {
        return "Lvro{" +
                "id=" + id +
                ", titulo=' " + titulo + '\'' +
                ", idioma=" + idioma +
                ", numeroBaixar=" + numeroBaixar +
                ", autor=" + autor +
                '}';
    }
}
