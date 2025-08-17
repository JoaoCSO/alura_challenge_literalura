package com.literalura.principal;

import com.literalura.model.*;
import com.literalura.repository.AutorRepository;
import com.literalura.repository.LivroRepository;
import com.literalura.service.ConsumoApi;
import com.literalura.service.ConverteDados;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";
    private LivroRepository repositorioLivro;
    private AutorRepository repositorioAutor;

    public Principal(LivroRepository repositorioLivro, AutorRepository repositorioAutor) {
        this.repositorioLivro = repositorioLivro;
        this.repositorioAutor = repositorioAutor;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    
                    ===== LITERALURA =====
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em determinado ano
                    5 - Listar livros em um determinado idioma
                    0 - Sair
                    ======================
                    """;

            System.out.println(menu);
            System.out.print("Escolha uma opção: ");

            try {
                opcao = leitura.nextInt();
                leitura.nextLine();

                switch (opcao) {
                    case 1 -> buscarLivroPorTitulo();
                    case 2 -> listarLivrosRegistrados();
                    case 3 -> listarAutoresRegistrados();
                    case 4 -> listarAutoresVivosEmAno();
                    case 5 -> listarLivrosPorIdioma();
                    case 0 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: Digite um número válido!");
                leitura.nextLine();
                opcao = -1;
            }
        }
    }

    private void buscarLivroPorTitulo() {
        System.out.print("Digite o nome do livro que deseja buscar: ");
        var tituloLivro = leitura.nextLine();

        try {
            var json = consumo.obterDados(ENDERECO + tituloLivro.replace(" ", "%20"));
            var dadosResposta = conversor.obterDados(json, DadosResposta.class);

            if (dadosResposta.resultados().isEmpty()) {
                System.out.println("Livro não encontrado!");
                return;
            }

            DadosLivro dadosLivro = dadosResposta.resultados().get(0);
            Livro livro = new Livro(dadosLivro);

            // Verificar se já existe
            List<Livro> livroExistente = repositorioLivro.findAll()
                    .stream()
                    .filter(l -> l.getTitulo().equalsIgnoreCase(livro.getTitulo()))
                    .toList();

            if (!livroExistente.isEmpty()) {
                System.out.println("Livro já registrado!");
                System.out.println(livroExistente.get(0));
                return;
            }

            // Processar autor
            if (!dadosLivro.autores().isEmpty()) {
                DadosAutor dadosAutor = dadosLivro.autores().get(0);
                Optional<Autor> autorExistente = repositorioAutor
                        .findByNomeContainingIgnoreCase(dadosAutor.nome());

                if (autorExistente.isPresent()) {
                    livro.setAutor(autorExistente.get());
                } else {
                    Autor autor = new Autor(dadosAutor);
                    autor = repositorioAutor.save(autor);
                    livro.setAutor(autor);
                }
            }

            repositorioLivro.save(livro);
            System.out.println("Livro salvo com sucesso!");
            System.out.println(livro);

        } catch (Exception e) {
            System.out.println("Erro ao buscar livro: " + e.getMessage());
        }
    }

    private void listarLivrosRegistrados() {
        List<Livro> livros = repositorioLivro.findAll();

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro registrado!");
        } else {
            System.out.println("\n===== LIVROS REGISTRADOS =====");
            livros.forEach(System.out::println);
        }
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = repositorioAutor.findAll();

        if (autores.isEmpty()) {
            System.out.println("Nenhum autor registrado!");
        } else {
            System.out.println("\n===== AUTORES REGISTRADOS =====");
            autores.forEach(System.out::println);
        }
    }

    private void listarAutoresVivosEmAno() {
        System.out.print("Digite o ano para verificar autores vivos: ");
        try {
            var ano = leitura.nextInt();
            List<Autor> autoresVivos = repositorioAutor.findAutoresVivosEmAno(ano);

            if (autoresVivos.isEmpty()) {
                System.out.println("Nenhum autor encontrado vivo no ano " + ano);
            } else {
                System.out.println("\n===== AUTORES VIVOS EM " + ano + " =====");
                autoresVivos.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Erro: Digite um ano válido!");
            leitura.nextLine();
        }
    }

    private void listarLivrosPorIdioma() {
        var menuIdiomas = """
                
                Escolha um idioma:
                1 - Inglês (en)
                2 - Português (pt)
                3 - Espanhol (es)
                4 - Francês (fr)
                """;

        System.out.println(menuIdiomas);
        System.out.print("Digite sua opção: ");

        try {
            var opcaoIdioma = leitura.nextInt();
            String idioma = switch (opcaoIdioma) {
                case 1 -> "en";
                case 2 -> "pt";
                case 3 -> "es";
                case 4 -> "fr";
                default -> {
                    System.out.println("Opção inválida!");
                    yield null;
                }
            };

            if (idioma != null) {
                List<Livro> livrosPorIdioma = repositorioLivro.findByIdiomaContainingIgnoreCase(idioma);

                if (livrosPorIdioma.isEmpty()) {
                    System.out.println("Nenhum livro encontrado neste idioma!");
                } else {
                    System.out.println("\n===== LIVROS EM " + idioma.toUpperCase() + " =====");
                    livrosPorIdioma.forEach(System.out::println);
                    System.out.println("Total: " + livrosPorIdioma.size() + " livros");
                }
            }
        } catch (Exception e) {
            System.out.println("Erro: Digite uma opção válida!");
            leitura.nextLine();
        }
    }
}