package com.example.tes;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class controllerMain {

    @GetMapping("/main")
    public String index() {
        return "index";
    }

    @GetMapping("/book/{id}")
    public String bookDetail(@PathVariable int id) {
        return "bookdetail";
    }

    @GetMapping("/booklist")
    public String booklist() {
        return "booklist";
    }

    @GetMapping("/hello")
    public String Hello() {
        return "<h1>Hello World</h1>";
    }
}
