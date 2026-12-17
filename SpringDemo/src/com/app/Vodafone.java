package com.app;

public class Vodafone implements Sim {

    public Vodafone() {
        System.out.println("Vodafone default called");
    }

    @Override
    public void calling() {
        System.out.println("Calling Vodafone SIM");
    }

    @Override
    public void data() {
        System.out.println("Browsing data using Vodafone SIM");
    }
}