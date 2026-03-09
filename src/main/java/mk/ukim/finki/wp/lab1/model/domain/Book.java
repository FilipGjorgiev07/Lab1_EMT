package mk.ukim.finki.wp.lab1.model.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mk.ukim.finki.wp.lab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.lab1.model.domain.enums.Category;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Book extends BaseAuditableEntity {

    private String name;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Enumerated(EnumType.STRING)
    private BookState state;

    private Integer availableCopies;

    @ManyToOne
    private Author author;

    public Book(String name, Category category, BookState state, Integer availableCopies, Author author) {
        this.name = name;
        this.category = category;
        this.state = state;
        this.availableCopies = availableCopies;
        this.author = author;
    }
}
