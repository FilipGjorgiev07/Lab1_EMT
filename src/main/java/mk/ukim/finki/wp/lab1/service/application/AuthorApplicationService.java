package mk.ukim.finki.wp.lab1.service.application;

import java.util.List;
import mk.ukim.finki.wp.lab1.model.dto.CreateAuthorDto;
import mk.ukim.finki.wp.lab1.model.dto.DisplayAuthorDto;

public interface AuthorApplicationService {

    List<DisplayAuthorDto> findAll();

    DisplayAuthorDto save(CreateAuthorDto createAuthorDto);

    DisplayAuthorDto update(Long id, CreateAuthorDto createAuthorDto);

    void delete(Long id);
}