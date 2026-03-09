package mk.ukim.finki.wp.lab1.service.application.impl;

import java.util.List;

import mk.ukim.finki.wp.lab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.lab1.model.domain.enums.Category;
import mk.ukim.finki.wp.lab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.lab1.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.lab1.model.domain.Author;
import mk.ukim.finki.wp.lab1.model.domain.Book;
import mk.ukim.finki.wp.lab1.repository.AuthorRepository;
import mk.ukim.finki.wp.lab1.service.application.BookApplicationService;
import mk.ukim.finki.wp.lab1.service.domain.BookService;
import org.springframework.stereotype.Service;

@Service
public class BookApplicationServiceImpl implements BookApplicationService {

    private final BookService bookService;
    private final AuthorRepository authorRepository;

    public BookApplicationServiceImpl(BookService bookService, AuthorRepository authorRepository) {
        this.bookService = bookService;
        this.authorRepository = authorRepository;
    }

    @Override
    public List<DisplayBookDto> findAll() {
        return DisplayBookDto.from(bookService.findAll());
    }

    @Override
    public DisplayBookDto save(CreateBookDto dto) {
        Author author = authorRepository.findById(dto.authorId()).orElseThrow();
        Book book = bookService.save(dto.toBook(author));
        return DisplayBookDto.from(book);
    }

    @Override
    public DisplayBookDto update(Long id, CreateBookDto dto) {
        Author author = authorRepository.findById(dto.authorId()).orElseThrow();
        Book book = bookService.update(id, dto.toBook(author));
        return DisplayBookDto.from(book);
    }

    @Override
    public void delete(Long id) {
        bookService.delete(id);
    }

    @Override
    public DisplayBookDto markAsRented(Long id) {
        return DisplayBookDto.from(bookService.markAsRented(id));
    }

    @Override
    public List<DisplayBookDto> filter(Category category, BookState state) {
        return bookService.filter(category, state)
                .stream()
                .map(DisplayBookDto::from)
                .toList();
    }
}