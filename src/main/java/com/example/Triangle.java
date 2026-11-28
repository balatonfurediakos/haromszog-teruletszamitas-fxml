package com.example;



public class Triangle{

    private double base;
    private double height;
    private double area;


    public Triangle() {}


    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }


    public double getBase() {
        return base;
    }


    public void setBase(double base) {
        this.base = base;
    }


    public double getHeight() {
        return height;
    }


    public void setHeight(double height) {
        this.height = height;
    }


    public double getArea() {
        double area = this.base * this.height / 2;
        return area;
    }

}