package com.isaque.readtrack.service;

import com.isaque.readtrack.dto.CreateBookDTO; // imports the DTO
import com.isaque.readtrack.model.Book; // imports the Entity
import com.isaque.readtrack.repository.BookRepository; // Imports the Repository
import lombok.RequiredArgsConstructor; // Imports the dependence injector from lombok
import org.springframework.stereotype.Service; // imports the Service notation

@Service // Tells spring that this class contains business rule
@RequiredArgsConstructor // automatically creates the dependency injection for final variables
public class BookService {

    // Injects the repository to use the DB commands
    private final BookRepository bookRepository;

    public Book saveBook(CreateBookDTO dto) {

        // New empty Book entity
        Book newBook = new Book();

        // Copy data from DTO (that came from internet (API)) to the entity
        newBook.setTitle(dto.getTitle());
        newBook.setAuthor(dto.getAuthor());
        newBook.setType(dto.getType());
        newBook.setTotalPages(dto.getTotalPages());

        // Security business rule (Initial Status standard)
        newBook.setStatus("TO_READ");

        // Tells the repository to save on PostgreSQL and returns the result
        return bookRepository.save(newBook);
    }
}
