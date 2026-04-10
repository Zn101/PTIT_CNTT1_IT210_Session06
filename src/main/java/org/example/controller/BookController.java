package org.example.controller;

import org.example.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class BookController {
    @GetMapping("/books")
    public String showAllBooks(ModelMap model) {
        List<Book> books= new ArrayList<>();
        books.add(new Book(1, "Book A", "Author A", 10.0));
        books.add(new Book(2, "Book B", "Author B", 20.0));
        books.add(new Book(3, "Book C", "Author C", 30.0));
        books.add(new Book(4, "Book D", "Author D", 40.0));
        model.addAttribute("books", books);
        return "book-list";
    }
}