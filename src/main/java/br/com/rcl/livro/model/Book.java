package br.com.rcl.livro.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Book(@JsonAlias("id") Integer id,
                   @JsonAlias("title") String title,
                   @JsonAlias("image") String image,
                   @JsonAlias("authors") List<Author> authors,
                   @JsonAlias("rating") Rating ratings) {
}
