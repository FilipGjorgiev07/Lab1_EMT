package mk.ukim.finki.wp.lab1.repository;

import mk.ukim.finki.wp.lab1.model.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {}

