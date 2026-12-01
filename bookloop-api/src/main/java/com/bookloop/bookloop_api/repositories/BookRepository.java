package com.bookloop.bookloop_api.repositories;

import com.bookloop.bookloop_api.entitis.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
