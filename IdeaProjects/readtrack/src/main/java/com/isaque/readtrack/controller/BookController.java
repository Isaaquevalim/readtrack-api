package com.isaque.readtrack.controller;

import com.isaque.readtrack.dto.CreateBookDTO; // brings the dto protection
import org.springframework.web.bind.annotation.*; // The web Spring Arsenal

@RestController // Tell spring that this class is an REST API
@RequestMapping("/books") // Define the base route for this controller, thats is "/books"
public class BookController {

    @PostMapping // Tells that functions is method HTTP POST
    public String createBook(@RequestBody CreateBookDTO dto){

        /**
         * @RequestBody notifies Spring to take the JSON that the user sends on the internet
         * and transforms automatically into the CreateBookDTO object.
         * Uses dto.getTitle() to take the title that the user sends to make the message
         * For now, just the success message until add all the DB and service logic
         */


        return "Book" + dto.getTitle() + " received with success on the base!";
    }
}
