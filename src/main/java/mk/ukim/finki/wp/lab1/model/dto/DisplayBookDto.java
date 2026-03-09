package mk.ukim.finki.wp.lab1.model.dto;

import java.util.List;
import mk.ukim.finki.wp.lab1.model.domain.Book;
import mk.ukim.finki.wp.lab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.lab1.model.domain.enums.Category;

public record DisplayBookDto(

        Long id,
        String name,
        Category category,
        BookState state,
        Integer availableCopies,
        Long authorId

) {

    public static DisplayBookDto from(Book book) {
        return new DisplayBookDto(
                book.getId(),
                book.getName(),
                book.getCategory(),
                book.getState(),
                book.getAvailableCopies(),
                book.getAuthor().getId()
        );
    }

    public static List<DisplayBookDto> from(List<Book> books) {
        return books.stream()
                .map(DisplayBookDto::from)
                .toList();
    }
}
