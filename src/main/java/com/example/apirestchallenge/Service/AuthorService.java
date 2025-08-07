package com.example.apirestchallenge.Service;


import com.example.apirestchallenge.Entity.Author;
import com.example.apirestchallenge.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepository authorRepository;

    public Author createAuth(Author author){
        return authorRepository.save(author);
    }

    public List<Author> getAllAuthor(){
        return authorRepository.findAll();
    }

    public Author findAuthById(Long id){
        return authorRepository.findById(id).orElse(null);
    }

}
