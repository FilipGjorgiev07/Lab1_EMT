package mk.ukim.finki.wp.lab1.model.dto;

import java.util.List;
import mk.ukim.finki.wp.lab1.model.domain.Author;

public record DisplayAuthorDto(

        Long id,
        String name,
        String surname,
        Long countryId

) {

    public static DisplayAuthorDto from(Author author) {
        return new DisplayAuthorDto(
                author.getId(),
                author.getName(),
                author.getSurname(),
                author.getCountry().getId()
        );
    }

    public static List<DisplayAuthorDto> from(List<Author> authors) {
        return authors.stream()
                .map(DisplayAuthorDto::from)
                .toList();
    }
}