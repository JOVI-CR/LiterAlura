package br.com.alura.challenge.principal;

import br.com.alura.challenge.model.*;
import br.com.alura.challenge.repository.AutorRepository;
import br.com.alura.challenge.repository.LivroRepository;
import br.com.alura.challenge.service.ConsumoApi;
import br.com.alura.challenge.service.ConverteDados;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO_BASE = "https://gutendex.com/books/";
    private LivroRepository livroRepository;
    private AutorRepository autorRepository;

    public Principal(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    ***************************************
                    Escolha o número de sua opção:
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros em um determinado idioma
                    
                    0 - Sair
                    ***************************************
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    buscarSalvarLivroPeloTitulo();
                    break;
                case 2:
                    listarLivrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosEmDeterminadoAno();
                    break;
                case 5:
                    listarLivrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private void buscarSalvarLivroPeloTitulo() {
        System.out.println("Digite o nome do livro que você deseja buscar:");
        var nomeLivro = leitura.nextLine();
        var enderecoBusca = ENDERECO_BASE + "?search=" + nomeLivro.replace(" ", "%20");

        String json = consumo.obterDados(enderecoBusca);
        DadosResultados dadosDaBusca = conversor.obterDados(json, DadosResultados.class);

        Optional<DadosLivro> dadosLivroOpt = dadosDaBusca.resultados().stream().findFirst();

        if (dadosLivroOpt.isPresent()) {
            DadosLivro dadosLivro = dadosLivroOpt.get();

            Optional<Livro> livroExistenteOpt = livroRepository.findByTituloContainingIgnoreCase(dadosLivro.titulo());
            if (livroExistenteOpt.isPresent()) {
                System.out.println("O livro '" + dadosLivro.titulo() + "' já está salvo no banco de dados.");
                return;
            }

            if (dadosLivro.autores() == null || dadosLivro.autores().isEmpty()) {
                System.out.println("Livro encontrado, mas não possui autor na API. Salvando sem autor.");
                Livro livro = new Livro(dadosLivro);
                livroRepository.save(livro);
                System.out.println(livro);
                return;
            }

            DadosAutor dadosAutor = dadosLivro.autores().get(0);
            Autor autor;

            Optional<Autor> autorExistenteOpt = autorRepository.findByNomeContainingIgnoreCase(dadosAutor.nome());
            if (autorExistenteOpt.isPresent()) {
                autor = autorExistenteOpt.get();
            } else {
                autor = new Autor(dadosAutor);
                autor = autorRepository.save(autor);
            }

            Livro livro = new Livro(dadosLivro);
            livro.setAutor(autor);
            livroRepository.save(livro);

            System.out.println("Livro salvo com sucesso!");
            System.out.println(livro);

        } else {
            System.out.println("Nenhum livro encontrado com esse título.");
        }
    }

    private void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAll();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro registrado no banco de dados.");
        } else {
            System.out.println("\n----- LIVROS REGISTRADOS -----");
            livros.forEach(System.out::println);
            System.out.println("----------------------------\n");
        }
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor registrado no banco de dados.");
        } else {
            System.out.println("\n----- AUTORES REGISTRADOS -----");
            autores.forEach(System.out::println);
            System.out.println("-----------------------------\n");
        }
    }

    private void listarAutoresVivosEmDeterminadoAno() {
        System.out.println("Digite o ano para pesquisar os autores vivos:");
        try {
            var ano = leitura.nextInt();
            leitura.nextLine();
            List<Autor> autoresVivos = autorRepository.findAutoresVivosEmAno(ano);
            if (autoresVivos.isEmpty()) {
                System.out.println("Nenhum autor vivo encontrado para o ano de " + ano + ".");
            } else {
                System.out.println("\n----- AUTORES VIVOS EM " + ano + " -----");
                autoresVivos.forEach(System.out::println);
                System.out.println("----------------------------------\n");
            }
        } catch (Exception e) {
            System.out.println("Ano inválido. Por favor, digite um número.");
            leitura.nextLine();
        }
    }

    private void listarLivrosPorIdioma() {
        var menuIdiomas = """
                ***************************************
                Escolha o idioma para a busca:
                es - espanhol
                en - inglês
                fr - francês
                pt - português
                ***************************************
                """;
        System.out.println(menuIdiomas);
        var idiomaEscolhido = leitura.nextLine();

        List<Livro> livrosPorIdioma = livroRepository.findByIdioma(idiomaEscolhido);

        if (livrosPorIdioma.isEmpty()) {
            System.out.println("Nenhum livro encontrado para o idioma: " + idiomaEscolhido);
        } else {
            System.out.println("\n----- LIVROS NO IDIOMA: " + idiomaEscolhido.toUpperCase() + " -----");
            livrosPorIdioma.forEach(System.out::println);
            System.out.println("----------------------------------\n");
        }
    }
}
