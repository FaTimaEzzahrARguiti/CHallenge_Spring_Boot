package com.example.apirestchallenge.Controller;


import com.example.apirestchallenge.Entity.Author;
import com.example.apirestchallenge.Service.AuthorService;
import com.example.apirestchallenge.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController{

    @Autowired
    private AuthorService authorService;


    @PostMapping
    public Author addAuthor(@RequestBody Author author){
        return authorService.createAuth(author);
    }

    @GetMapping
    public List<Author> getAll(){
        return authorService.getAllAuthor();
    }

    @GetMapping("/{id}")
    public Author findAuthorById(@PathVariable Long id){
        return authorService.findAuthById(id);
    }
}
