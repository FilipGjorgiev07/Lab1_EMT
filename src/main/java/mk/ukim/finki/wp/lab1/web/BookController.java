package mk.ukim.finki.wp.lab1.web;

import jakarta.validation.Valid;
import java.util.List;

import mk.ukim.finki.wp.lab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.lab1.model.domain.enums.Category;
import mk.ukim.finki.wp.lab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.lab1.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.lab1.service.application.BookApplicationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookApplicationService bookApplicationService;

    public BookController(BookApplicationService bookApplicationService) {
        this.bookApplicationService = bookApplicationService;
    }

    @GetMapping
    public List<DisplayBookDto> findAll() {
        return bookApplicationService.findAll();
    }

    @PostMapping
    public DisplayBookDto save(@Valid @RequestBody CreateBookDto createBookDto) {
        return bookApplicationService.save(createBookDto);
    }

    @PutMapping("/{id}")
    public DisplayBookDto update(
            @PathVariable Long id,
            @Valid @RequestBody CreateBookDto createBookDto
    ) {
        return bookApplicationService.update(id, createBookDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bookApplicationService.delete(id);
    }

    @PostMapping("/{id}/rent")
    public DisplayBookDto markAsRented(@PathVariable Long id) {
        return bookApplicationService.markAsRented(id);
    }

    @GetMapping("/filter")
    public List<DisplayBookDto> filter(
            @RequestParam(required = false) Category category,
            @RequestParam(required = false) BookState state
    ) {
        return bookApplicationService.filter(category, state);
    }
}