package models;

public class Event {

    int id;
    String name;
    int seats;

    public Event(int id, String name, int seats) {
        this.id = id;
        this.name = name;
        this.seats = seats;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSeats() {
        return seats;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + seats;
    }
}