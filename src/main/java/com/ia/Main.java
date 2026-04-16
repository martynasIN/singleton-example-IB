package com.ia;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Singleton mySingleObject = Singleton.getInstance();

        mySingleObject.sellSeats(10);

        mySingleObject.sellSeats(20);

        Singleton myNewSingleObject = Singleton.getInstance();

        myNewSingleObject.sellSeats(5);

        System.out.println(myNewSingleObject.getSeatsAvailable());
    }
}