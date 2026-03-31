package com.domexa.property.model;

public class Property {
    private String id;
    private String address;
    private String owner;
    private double rent;

    public Property() {
    }

    public Property(String id, String address, String owner, double rent) {
        this.id = id;
        this.address = address;
        this.owner = owner;
        this.rent = rent;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getRent() {
        return rent;
    }

    public void setRent(double rent) {
        this.rent = rent;
    }
}
