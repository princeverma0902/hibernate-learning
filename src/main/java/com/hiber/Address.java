package com.hiber;

import jakarta.persistence.*;
//import org.hibernate.annotations.Temporal;

import java.util.Date;

@Entity
@Table(name="student_address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private int addressId;

    @Column(length = 50,name = "STREET")
    private String street;

    @Column(name = "CITY", length = 100)
    private String city;

    @Column(name = "is_open")
    private boolean isOpen;

    @Transient   //no column will be formed of this name x
    private double x;

    @Column(name = "added_date")
    @Temporal(TemporalType.DATE)
    private Date addedDate;
//
//    @Lob
//    private byte[] image;

//    public Address(Date addedDate, byte[] image, boolean isOpen, double x, String city, String street, int addressId) {
//        this.addedDate = addedDate;
//        this.image = image;
//        this.isOpen = isOpen;
//        this.x = x;
//        this.city = city;
//        this.street = street;
//        this.addressId = addressId;
//    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public Date getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(Date addedDate) {
        this.addedDate = addedDate;
    }

//    public byte[] getImage() {
//        return image;
//    }

//    public void setImage(byte[] image) {
//        this.image = image;
//    }
}
