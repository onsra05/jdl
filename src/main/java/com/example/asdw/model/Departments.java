package com.example.asdw.model;

public class Departments {
    private int id;
    private String name;

    public Departments(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Departments() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
