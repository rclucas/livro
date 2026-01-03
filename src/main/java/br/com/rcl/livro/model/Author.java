package br.com.rcl.livro.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Author(@JsonAlias("id") Integer id,
                     @JsonAlias("name") String name ) {

    @Override
    public String toString() {
        return "'" + name + '\'' ;
    }
}
