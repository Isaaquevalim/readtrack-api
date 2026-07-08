package com.isaque.readtrack.repository;

import com.isaque.readtrack.model.Book; // make connection with Book Entity
import org.springframework.data.jpa.repository.JpaRepository; // Bring DB "superpowers" of the Spring
import org.springframework.stereotype.Repository; // Bring the tag of Repository

@Repository // tag that warns the Spring the file type
public interface BookRepository extends JpaRepository<Book, Long> {
    /**Here's is empty
     * Extends the JpaRepository
     * that means that Spring will creat invisibility
     * all the basic and generic commands
     */
}
