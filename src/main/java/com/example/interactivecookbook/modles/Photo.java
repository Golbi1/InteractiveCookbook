package com.example.interactivecookbook.modles;

import jakarta.persistence.*;

@Entity
@Table(name = "photos")
public class Photo extends Element {

    private String url;

    public Photo() {
    }

    public Photo(String url) {
        this.url = url;
    }

    @Override
    public void print() {
        System.out.println("Photo: " + url);
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}