package com.ia;

public class Singleton {
    private static Singleton singInstance = new Singleton();
    private int seatsAvailable;

    private Singleton() {
        seatsAvailable = 100;
    }

    public static Singleton getInstance() {
        return singInstance;
    }

    public void sellSeats(int x) {
        seatsAvailable = seatsAvailable - x;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }
}
