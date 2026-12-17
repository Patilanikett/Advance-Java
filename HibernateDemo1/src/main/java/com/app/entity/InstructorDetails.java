
package com.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class InstructorDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;

    @Column
    private String youtube_Channel;

    @Column
    private String hobby;

    public InstructorDetails() {
    }

    public InstructorDetails(String youtube_Channel, String hobby) {

        this.youtube_Channel = youtube_Channel;
        this.hobby = hobby;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getYoutube_Channel() {
        return youtube_Channel;
    }

    public void setYoutube_Channel(String youtube_Channel) {
        this.youtube_Channel = youtube_Channel;
    }

    public String getHobby() {
        return hobby;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }

    @Override
    public String toString() {
        return "InstructorDetails [Id=" + Id
                + ", youtube_Channel=" + youtube_Channel
                + ", hobby=" + hobby + "]";
    }
}
