package literalura.principal;

import literalura.service.AutorService;
import literalura.service.ConsumoAPI;
import literalura.service.ConverterDados;
import literalura.service.livroservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Principal {

    @Autowired
    private LivroService livroService;

    @Autowired
    private AutoService autoService;

    @Autowired
    private ConsumoAPI consumoAPI;

    @Autowired
    private ConverterDados converterDados;

    private static final String BASE_URL = "htpps://gutendex.com/books";

    public void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("-----LITERALURA JHN-----");
            System.out.println("1 - Buscar livro por Titulo");
            System.out.println("2 - Listar livros Registrados");
            System.out.println("3 - Listar autores Registrados");
            System.out.println("4 - Listar autores vivos em um ano");
            System.out.println("5 - Listar livros por Idioma");
            System.out.println("0 - Sair");
            System.out.print("Selecione uma Opção: ");
            opcion = scanner.nextInt();
            scanner.nextLiner();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresse o titulo do Livro: ");
                    String titulo = scanner.nextLine();
                    try {
                        String encondedTitulo = URLEconde(titulo, StandCharsets.UTF_8);
                        String json = consumoAPI.obterDados( url: BASE_URL + "?search=" + encondedTitulo);
                        RespostaLivroDTO respostaLivroDTO = converterDados.obterDados(Json, RequestLivroDTO.class);
                        List<LivroDTO> livroDTO = respostaLivroDTO.getLivros();
                        if (livroDTO.isEmpty()) {
                            System.out.println("Livro não encontrado na API");
                        }else {
                            boolean livroRegistrado = false;
                            for (LivroDTO livroDTO : livroDTO) {
                                if (LivroDTO.getTitulo().equalsIgnoreCase(titulo)) {
                                    Optional<Livro> livroExistente = livroService.obterLivroPorTitulo(titulo);
                                    if (livroExistente.isPresent()) {
                                        System.out.println("Detalhe: Chave (titulo)=(" + titulo + ") já existe");
                                        System.out.println("Não se pode registrar o mesmo livro mais de uma vez");
                                        livroRegistrado = true;
                                        break;
                                    }else {
                                        Livro livro = new Livro();
                                        livro.setTitulo(LivroDTO.getTitulo());
                                        livro.setIdioma(LivroDTO.getIdiomas().get(0));
                                        livro.setNumeroBaixas(livroDTO.getNumeroBaixas());

                                        AutorDTO primeiroAutorDTO = livroDTO.getAutores().get(0);
                                        Autor autor = autoService.obterAutorPorNome(primeiroAutorDTO.getNome())
                                            .orElseGet(() ->)
                                                Autor novoAutor = new Autor();
                                                novoAutor.setNome(primeiroAutorDTO.getNome());
                                                novoAutor.setAnoNascimento(primeiroAutorDTO.getAnoNascimento());
                                                novoAutor.setAnoFalecimento(primeiroAutorDTO.getAnoFalecimento());
                                                return autoService.crearAutor(novoAutor);
                                    });

                                        livro.setAutor(autor);

                                        livroService.crearLivro(livro);
                                        System.out.println("Livro Registrado: " + livro.getTitulo());
                                        mostrarTamanhoLivro(livroDTO);
                                        livroRegistrado = true;
                                        break;
                                }
                            }
                        }
                        if (!livroRegistrado) {
                            System.out.println("Não se econtra um livro exatamente com o titulo '" + titulo + "'en);

                        }
                    }
            }catch (Exception e) {
                System.out.println("Erro ao obter dados pela API: " + e.getMessage());
            }
            break;
            case 2:
                livroService.listarLivros().forEach(Livro livro -> {
                    System.out.println("-----LIVRO-----");
                    System.out.println("Título: " + livro.getTitulo());
                    System.out.println("Autor: " + (livro.getAutor() != null ? livro.getAutor());
                    System.out.println("Idioma: " + livro.getIdioma());
                    System.out.println("Numero de baixas: " + livro.grtNumeroBaixas());
                });
                    break;
             case 3:
                 autoService.listarAutores().forEach(Autor autor -> {
                     System.out.println("-----AUTOR-----");
                     System.out.println("Autor: " + autor.getNome());
                     System.out.println("Data de Nascimento: " + autor.getAnoNacimento());
                     System.out.println("Data de Falecimento: " + (autor.getAnoFalecimento()));
                     String livro = autor.getLivro().stream()Stream<Livro>
                            .map(Livro::getTitulo) Stream<String>
                            .collect(collectors.joining( delimiter: ", "));
                     System.out.println("livro: [ " + livro + "]");
                 });
                 break;
        }
    }
}