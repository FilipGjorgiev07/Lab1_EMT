package mk.ukim.finki.wp.lab1.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import mk.ukim.finki.wp.lab1.model.domain.Author;
import mk.ukim.finki.wp.lab1.model.domain.Country;

public record CreateAuthorDto(

        @NotBlank
        String name,

        @NotBlank
        String surname,

        @NotNull
        Long countryId

) {

    public Author toAuthor(Country country) {
        return new Author(name, surname, country);
    }
}
