package com.app.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Human {

    @Autowired
    @Qualifier("HumanHeart")
    private Heart heart;

    public Human() {}

    @Autowired
    public void setHeart(
            @Qualifier("HumanHeart") Heart heart) {

        System.out.println("In Setter of Heart");
        this.heart = heart;
    }

    @Autowired
    public Human(
            @Qualifier("OctopusHeart") Heart heart) {

        System.out.println("Param Constructor Called");
        this.heart = heart;
    }
}