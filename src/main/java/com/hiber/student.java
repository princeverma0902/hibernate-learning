package com.hiber;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class student {

    @Id
    private int id;
    private String cityname;
    private String name;

    private certificate certi;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCityname() {
        return cityname;
    }

    public void setCityname(String cityname) {
        this.cityname = cityname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public certificate getCerti() {
        return certi;
    }

    public void setCerti(certificate certi) {
        this.certi = certi;
    }

    @Override
    public String toString() {
        return "student{" +
                "id=" + id +
                ", cityname='" + cityname + '\'' +
                ", name='" + name + '\'' +
                ", certi=" + certi +
                '}';
    }
}
