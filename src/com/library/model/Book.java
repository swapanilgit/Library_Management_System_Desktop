package com.library.model;

public class Book {
    private int id;
    private String isbn, title, author, genre;
    private int year, quantity, available;

    public Book(String isbn, String title, String author, String genre, int year, int quantity) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.year = year;
        this.quantity = quantity;
        this.available = quantity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public int getYear() { return year; }
    public int getQuantity() { return quantity; }
    public int getAvailable() { return available; }

    public void setAvailable(int available) { this.available = available; }
}