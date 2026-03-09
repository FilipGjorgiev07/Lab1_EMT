package mk.ukim.finki.wp.lab1.model.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import mk.ukim.finki.wp.lab1.model.domain.Author;
import mk.ukim.finki.wp.lab1.model.domain.Book;
import mk.ukim.finki.wp.lab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.lab1.model.domain.enums.Category;

public record CreateBookDto(

        @NotBlank
        String name,

        @NotNull
        Category category,

        @NotNull
        BookState state,

        @Min(0)
        Integer availableCopies,

        Long authorId

) {

    public Book toBook(Author author) {
        return new Book(name, category, state, availableCopies, author);
    }
}