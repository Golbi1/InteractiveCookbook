package com.example.interactivecookbook.modles;

public class Photo implements Element {

    private String url;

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
}