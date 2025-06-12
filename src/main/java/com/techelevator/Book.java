package com.techelevator;

import java.io.PrintWriter;

public class Book extends Product {

    private String author;
    private int ISBN;
    private int pageCount;


    public Book(String type, String title, int year, String genre, String uniqueID, double price, String author, int ISBN, int pageCount, int quantity) {
        super(type, title, year, genre, uniqueID, price, quantity);
        this.author = author;
        this.ISBN = ISBN;
        this.pageCount = pageCount;
    }

    public String getAuthor() {
        return author;
    }

    public int getISBN() {
        return ISBN;
    }

    public int getPageCount() {
        return pageCount;
    }
}
