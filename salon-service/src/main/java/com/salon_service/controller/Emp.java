package com.salon_service.controller;

import lombok.Data;

@Data
public class Emp {

    private int id;
    private String name;
    private  String dept;
    private String location;
    private Double salary;

    public Emp(int id, String name, String dept, String location, Double salary) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.location = location;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dept='" + dept + '\'' +
                ", location='" + location + '\'' +
                ", salary=" + salary +
                '}';
    }
}
