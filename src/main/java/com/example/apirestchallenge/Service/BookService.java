package com.example.apirestchallenge.Service;

import com.example.apirestchallenge.Entity.Book;
import com.example.apirestchallenge.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class BookService {

    @Autowired
    private  BookRepository bookRepository;



    public Book createBook(Book book){
    return bookRepository.save(book);
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book findById(Long id){
        return bookRepository.findById(id).orElse(null);
    }

    public void deleteBook(Long id){
        bookRepository.deleteById(id);
    }

    public Book updateBook(Long id, Book updatedBook){
    Book existingBook = bookRepository.findById(id).orElse(null);
            if(existingBook != null){
                existingBook.setTitle(updatedBook.getTitle());
                existingBook.setIsbn(updatedBook.getIsbn());
                existingBook.setAuthor(updatedBook.getAuthor());
                return bookRepository.save(existingBook);
            }else {
                return null;
            }
    }
}
