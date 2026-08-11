package com.isaque.readtrack.model;

import jakarta.persistence.*; // imports the data bank notations
import lombok.Data; // imports the lombok library

@Data // Make Lombok create automatically getters and setters
@Entity // Make Spring know that is a table DB
@Table(name = "book") // Force the postgres to call the table "book" in lowercase
public class Book {

    @Id // Warns that camp is the primary key to JPA, who connect to DB
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Makes postgres do the auto-Increment (1, 2, 3...)
    private Long id; // BIGINT in Java is Long

    private String type; // String in Java, VARCHAR in SQL
    private String title;
    private String author;
    private Integer totalPages; // Integer in Java, INT in SQL
    private String status;
}