package mk.ukim.finki.wp.lab1.web;

import jakarta.validation.Valid;
import java.util.List;
import mk.ukim.finki.wp.lab1.model.dto.CreateAuthorDto;
import mk.ukim.finki.wp.lab1.model.dto.DisplayAuthorDto;
import mk.ukim.finki.wp.lab1.service.application.AuthorApplicationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorApplicationService authorApplicationService;

    public AuthorController(AuthorApplicationService authorApplicationService) {
        this.authorApplicationService = authorApplicationService;
    }

    @GetMapping
    public List<DisplayAuthorDto> findAll() {
        return authorApplicationService.findAll();
    }

    @PostMapping
    public DisplayAuthorDto save(@Valid @RequestBody CreateAuthorDto createAuthorDto) {
        return authorApplicationService.save(createAuthorDto);
    }

    @PutMapping("/{id}")
    public DisplayAuthorDto update(
            @PathVariable Long id,
            @Valid @RequestBody CreateAuthorDto createAuthorDto
    ) {
        return authorApplicationService.update(id, createAuthorDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        authorApplicationService.delete(id);
    }
}