package mk.ukim.finki.wp.lab1.service.domain;

import java.util.List;
import mk.ukim.finki.wp.lab1.model.domain.Book;

public interface BookService {

    List<Book> findAll();

    Book save(Book book);

    Book update(Long id, Book book);

    void delete(Long id);

    Book markAsRented(Long id);
}