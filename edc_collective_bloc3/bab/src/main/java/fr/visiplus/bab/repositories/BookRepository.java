package fr.visiplus.bab.repositories;

import fr.visiplus.bab.entities.BookStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fr.visiplus.bab.entities.Book;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
   Optional<List<Book>> findAllByStatus(BookStatus status);
}
