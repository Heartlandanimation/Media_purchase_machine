package com.techelevator;

public class Product extends Application{

    private String type;

    private String title;

    private int year;

    private String genre;

    private String uniqueID;

    private double price;

    private String creator;

    private int quantity;

    public Product(String type, String title, int year, String genre, String uniqueID, double price, String creator){
        this.type = type;
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.uniqueID = uniqueID;
        this.price = price;
        this.creator = creator;
    }
}
