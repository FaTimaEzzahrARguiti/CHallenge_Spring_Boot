package com.example.apirestchallenge.Repository;

import com.example.apirestchallenge.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface BookRepository extends JpaRepository<Book,Long> {

    @Query("SELECT b from Book b where b.datePub=:date1 and b.datePub=:date2")
    List<Book> findByDate(LocalDate date1,LocalDate date2);


    @Query("SELECT b from Book b ORDER BY b.datePub desc")
    List<Book> selectDesc();

    @Query("SELECT count(b) AS total FROM Book b")
    int getTotalBooks();
}
