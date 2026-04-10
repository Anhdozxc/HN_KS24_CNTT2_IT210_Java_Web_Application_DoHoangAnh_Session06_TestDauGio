package com.bookstore.controller;

import com.bookstore.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class BookController {
    private List<Book> list = Arrays.asList(
            new Book(1,"Java", "A", 200000),
            new Book (2, "Spring", "B", 350000),
            new Book(3, "HTML", "C", 150000),
            new Book(4, "Clean Code", "D", 500000)
    );
    @GetMapping("/books")
    public String list(Model model){
        model.addAttribute("books", list);
        model.addAttribute("title","Danh sach sach");
        return "book-list";
    }
    @GetMapping("/books/{id}")
    public String detail(@PathVariable int id, Model model) {
        Book found = null;
        for (Book b : list) {
            if (b.getId() == id) {
                found = b;
            }
        }
        model.addAttribute("book", found);
        model.addAttribute("title", "Chi tiet sach");
        return "book-detail";
    }
}
