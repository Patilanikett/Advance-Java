package com.app;

public class Jio implements Sim {

    public Jio() {

        System.out.println("Jio default called");

    }

    @Override
    public void calling() {

        System.out.println("Calling Jio SIM");

    }

    @Override
    public void data() {

        System.out.println("Browsing data using Jio SIM");

    }

}