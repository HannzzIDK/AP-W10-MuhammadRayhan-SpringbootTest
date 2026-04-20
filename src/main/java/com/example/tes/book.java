package com.example.tes;

public class book {
    private String name;
    private String author;
    private String description;

    public book(String name, String author, String description) {
        this.name = name;
        this.author = author;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getDescription() {
        return description;
    }

    // custom method, honestly bingung dikit apa bagus untuk custom method nya
    public String formattedTitle() {
        return this.name + " By " + this.author;
    }
}
