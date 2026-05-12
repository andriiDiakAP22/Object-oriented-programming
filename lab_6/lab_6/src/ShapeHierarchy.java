abstract class Shape {
    public abstract double getVolume();
}

abstract class SolidOfRevolution extends Shape {
    protected double radius;
    public double getRadius() { return radius; }
}

class Ball extends SolidOfRevolution {
    public Ball(double radius) { this.radius = radius; }
    @Override
    public double getVolume() { return (4.0/3.0) * Math.PI * Math.pow(radius, 3); }
}

class Cylinder extends SolidOfRevolution {
    private double height;
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }
    @Override
    public double getVolume() { return Math.PI * Math.pow(radius, 2) * height; }
}

class Pyramid extends Shape {
    private double s, h;
    public Pyramid(double s, double h) { this.s = s; this.h = h; }
    @Override
    public double getVolume() { return (1.0/3.0) * s * h; }
}