package com.isaque.readtrack.controller;

import com.isaque.readtrack.dto.CreateBookDTO; // brings the dto protection
import org.springframework.web.bind.annotation.*; // The web Spring Arsenal
import com.isaque.readtrack.model.Book; // class Book
import com.isaque.readtrack.service.BookService; // Book service
import lombok.RequiredArgsConstructor; // Lombok Injection
import org.springframework.http.HttpStatus; // Status of the HTTP
import org.springframework.http.ResponseEntity; // Imports the response envelope
import org.springframework.web.bind.annotation.*;

@RestController // Tell spring that this class is an REST API
@RequestMapping("/books") // Define the base route for this controller, thats is "/books"
@RequiredArgsConstructor
public class BookController {

    // Communication between Service and Controller
    private final BookService bookService;

    @PostMapping // Tells that functions is method HTTP POST
    public ResponseEntity<Book> createBook(@RequestBody CreateBookDTO dto){
        /**
         * @RequestBody notifies Spring to take the JSON that the user sends on the internet
         * and transforms automatically into the CreateBookDTO object.
         * Uses dto.getTitle() to take the title that the user sends to make the message
         **/

        // Makes service process and save the book
        Book savedBook = bookService.saveBook(dto);

        // returns the saved book to internet with 201 status (that means CREATED, 200 is "OK1")
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }
}
