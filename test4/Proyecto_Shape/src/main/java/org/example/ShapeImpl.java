package org.example;

public abstract class ShapeImpl implements Shape {

    private String name;
    private double positionX;
    private double positionY;
    private double width;
    private double height;

    public ShapeImpl(String name, double positionX, double positionY, double width, double height) {
        this.name = name;
        this.positionX = positionX;
        this.positionY = positionY;
        this.width = width;
        this.height = height;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public double getPositionX() {
        return this.positionX;
    }

    @Override
    public void setPositionX(double positionX) {
        this.positionX = positionX;
    }

    @Override
    public double getPositionY() {
        return this.positionY;
    }

    @Override
    public void setPositionY(double positionY) {
        this.positionY = positionY;
    }

    @Override
    public double getWidth() {
        return this.width;
    }

    @Override
    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    public double getHeight() {
        return this.height;
    }

    @Override
    public void setHeight(double height) {
        this.height = height;
    }
}
