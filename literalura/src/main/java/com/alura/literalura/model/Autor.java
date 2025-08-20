peckage literalura.model;


    import jakarta.persistence.Entity;
    import jakarta.persistence.GeneratedValue;
    import jakarta.persistence.Id
    import jakarta.persistence.Table;

    @Entity
    @Table(name = "Autores")
    public class Autor {

       @Id
       @GeneratedValue(strategy - GenerationType.IDENTITY)
        private long id;

        private String nome;

        private  int anoNascimento;

        private Integer anoFalecimento;

        @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, orphanRemoval = true)
        private  List<Livro> livros;

        public long getId() {
            return id;
        }

        public void setId(long id) {
            this.id = id;
        }

        public String getNome() {
            return nome;
        }

        public int getAnoNascimento() {
            return anoNascimento;
        }

        public void setAnoNascimento(int anoNascimento) {
            this.anoNascimento = anoNascimento;
        }

        public Integer getAnoFalecimento() {
            return anoFalecimento;
        }

        public void setAnoFalecimento(Integer anoFalecimento) {
            this.anoFalecimento = anoFalecimento;
        }

        public List<Livro> getLivros() {
            return livros;
        }

        public void setLivros(List<Livro> livros) {
            this.livros = livros;
        }

        @Override
        public string toString() {
            return "Autor{" +
                    "id=" + id +
                    ", nome=' " + nome + '\'' +
                    ", anoNascimento=" + anoNascimento +
                    ", anoFalecimento=" + anoFalecimento +
                    ", libvros=" + livros +
                    '}';
        }
    }