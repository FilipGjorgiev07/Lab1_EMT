package mk.ukim.finki.wp.lab1.service.application;


import java.util.List;

import mk.ukim.finki.wp.lab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.lab1.model.domain.enums.Category;
import mk.ukim.finki.wp.lab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.lab1.model.dto.DisplayBookDto;

public interface BookApplicationService {

    List<DisplayBookDto> findAll();

    DisplayBookDto save(CreateBookDto createBookDto);

    DisplayBookDto update(Long id, CreateBookDto createBookDto);

    void delete(Long id);

    DisplayBookDto markAsRented(Long id);

    List<DisplayBookDto> filter(Category category, BookState state);
}