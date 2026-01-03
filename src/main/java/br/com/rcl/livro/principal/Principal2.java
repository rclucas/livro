package br.com.rcl.livro.principal;

import br.com.rcl.livro.model.Book;
import br.com.rcl.livro.model.Dados;
import br.com.rcl.livro.service.ConsumirAPI;
import br.com.rcl.livro.service.ConverterDados;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Principal2 {
    private Scanner leitura = new Scanner(System.in);
    private ApiKey apiKey = new ApiKey();
    private final String URL_BASE = "https://api.bigbookapi.com/search-books?api-key=" + apiKey.getApiKey();
    //https://api.bigbookapi.com/search-books?api-key=YOUR-API-KEY&query=romance
    private ConsumirAPI consumo = new ConsumirAPI();
    private ConverterDados conversor = new ConverterDados();

    public void exibeMenu(){
        var menu = """
                 ***** BUSCA LITERÁRIA *****
                 Digite o nome do livro:
                 """;
        System.out.println(menu);
        var tituloPesquisa = leitura.nextLine();
        String endereco = URL_BASE + "&query=" + tituloPesquisa.toLowerCase().replace(" ", "+");
        var json = consumo.obterDados(endereco);
//        System.out.println(json);
        var livros = conversor.obterDados(json, Dados.class);
        printLivros(livros);
    }

    private void printLivros(Dados livros) {
        List<Book> listaLivros = livros.books().stream()
                .flatMap(List::stream)
                .sorted(Comparator.comparing(Book::title))
                .toList();
        listaLivros.forEach(book -> System.out.println(book.title() + "\n\t Autor(es): " + book.authors().toString() +
                "\n\t Avaliação: " + book.ratings().average() ));
    }

}
