package com.isaque.readtrack.dto;

import lombok.Data; // imports Lombok library

@Data // Notation that create automaticaly methods Getters e Setters
public class CreateBookDTO {

    // for a plus security layer, do not add Id and status to DTO archives

    private String type; // String in Java, VARCHAR in SQL
    private String title;
    private String author;
    private Integer totalPages; // Integer in Java, INT in SQL

}