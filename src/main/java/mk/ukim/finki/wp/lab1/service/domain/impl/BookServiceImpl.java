package mk.ukim.finki.wp.lab1.service.domain.impl;

import java.util.List;
import mk.ukim.finki.wp.lab1.model.domain.Book;
import mk.ukim.finki.wp.lab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.lab1.model.domain.enums.Category;
import mk.ukim.finki.wp.lab1.repository.BookRepository;
import mk.ukim.finki.wp.lab1.service.domain.BookService;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book update(Long id, Book book) {
        Book existing = bookRepository.findById(id).orElseThrow();

        existing.setName(book.getName());
        existing.setCategory(book.getCategory());
        existing.setState(book.getState());
        existing.setAvailableCopies(book.getAvailableCopies());
        existing.setAuthor(book.getAuthor());

        return bookRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Book markAsRented(Long id) {
        Book book = bookRepository.findById(id).orElseThrow();

        if (book.getAvailableCopies() > 0) {
            book.setAvailableCopies(book.getAvailableCopies() - 1);
        }

        return bookRepository.save(book);
    }

    @Override
    public List<Book> filter(Category category, BookState state) {
        return bookRepository.findAll()
                .stream()
                .filter(book -> category == null || book.getCategory().equals(category))
                .filter(book -> state == null || book.getState().equals(state))
                .toList();
    }
}