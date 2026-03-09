package mk.ukim.finki.wp.lab1.service.domain.impl;

import java.util.List;
import mk.ukim.finki.wp.lab1.model.domain.Author;
import mk.ukim.finki.wp.lab1.repository.AuthorRepository;
import mk.ukim.finki.wp.lab1.service.domain.AuthorService;
import org.springframework.stereotype.Service;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public Author save(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public Author update(Long id, Author author) {
        Author existing = authorRepository.findById(id).orElseThrow();

        existing.setName(author.getName());
        existing.setSurname(author.getSurname());
        existing.setCountry(author.getCountry());

        return authorRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        authorRepository.deleteById(id);
    }
}