package mk.ukim.finki.wp.lab1.service.application.impl;

import java.util.List;
import mk.ukim.finki.wp.lab1.model.dto.CreateAuthorDto;
import mk.ukim.finki.wp.lab1.model.dto.DisplayAuthorDto;
import mk.ukim.finki.wp.lab1.model.domain.Author;
import mk.ukim.finki.wp.lab1.model.domain.Country;
import mk.ukim.finki.wp.lab1.repository.CountryRepository;
import mk.ukim.finki.wp.lab1.service.application.AuthorApplicationService;
import mk.ukim.finki.wp.lab1.service.domain.AuthorService;
import org.springframework.stereotype.Service;

@Service
public class AuthorApplicationServiceImpl implements AuthorApplicationService {

    private final AuthorService authorService;
    private final CountryRepository countryRepository;

    public AuthorApplicationServiceImpl(AuthorService authorService,
                                        CountryRepository countryRepository) {
        this.authorService = authorService;
        this.countryRepository = countryRepository;
    }

    @Override
    public List<DisplayAuthorDto> findAll() {
        return DisplayAuthorDto.from(authorService.findAll());
    }

    @Override
    public DisplayAuthorDto save(CreateAuthorDto dto) {
        Country country = countryRepository.findById(dto.countryId()).orElseThrow();
        Author author = authorService.save(dto.toAuthor(country));
        return DisplayAuthorDto.from(author);
    }

    @Override
    public DisplayAuthorDto update(Long id, CreateAuthorDto dto) {
        Country country = countryRepository.findById(dto.countryId()).orElseThrow();
        Author author = authorService.update(id, dto.toAuthor(country));
        return DisplayAuthorDto.from(author);
    }

    @Override
    public void delete(Long id) {
        authorService.delete(id);
    }
}
