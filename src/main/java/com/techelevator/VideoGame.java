package com.techelevator;

public class VideoGame extends Product{
    private String platform;
    private String developer;
    private String eSRB;

    public VideoGame(String type, String title, int year, String genre, String uniqueID, double price, String platform, String developer, String eSRB, int quantity) {
        super(type, title, year, genre, uniqueID, price, quantity);
        this.platform = platform;
        this.developer = developer;
        this.eSRB = eSRB;
    }

    public String getPlatform() {
        return platform;
    }

    public String getDeveloper() {
        return developer;
    }

    public String geteSRB() {
        return eSRB;
    }
}
