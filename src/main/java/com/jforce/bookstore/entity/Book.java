package com.jforce.bookstore.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "books", uniqueConstraints = {
        @UniqueConstraint(name = "uk_isbn", columnNames = { "isbn" })
})
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String  title;
    private String isbn;
    private String description;
    private String author;
    private String publisher;
    private LocalDate publicationDate;
    private Double reviews;
    private String genre;
    private Boolean status;
    private Long inventory;
    private Boolean active;
}
