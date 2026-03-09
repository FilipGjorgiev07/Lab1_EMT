package mk.ukim.finki.wp.lab1.service.domain;

import java.util.List;
import mk.ukim.finki.wp.lab1.model.domain.Book;
import mk.ukim.finki.wp.lab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.lab1.model.domain.enums.Category;

public interface BookService {

    List<Book> findAll();

    Book save(Book book);

    Book update(Long id, Book book);

    void delete(Long id);

    Book markAsRented(Long id);

    List<Book> filter(Category category, BookState state);

}