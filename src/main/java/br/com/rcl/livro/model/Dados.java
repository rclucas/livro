package br.com.rcl.livro.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Dados(@JsonAlias("available") String available,
                    @JsonAlias("number") Integer number,
                    @JsonAlias("offset") Integer offset,
                    @JsonAlias("books") List<List<Book>> books) {
}
