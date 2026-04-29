package model;

public class TourPackage {
    private int id;
    private String name;
    private String destination;
    private double price;
    private int duration;

    public TourPackage() {}

    public TourPackage(String name, String destination, double price, int duration) {
        this.name = name;
        this.destination = destination;
        this.price = price;
        this.duration = duration;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }
    public int getDuration() { return duration; }
}