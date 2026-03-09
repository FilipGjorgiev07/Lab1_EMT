package mk.ukim.finki.wp.lab1.service.domain;

import java.util.List;
import mk.ukim.finki.wp.lab1.model.domain.Author;

public interface AuthorService {

    List<Author> findAll();

    Author save(Author author);

    Author update(Long id, Author author);

    void delete(Long id);
}