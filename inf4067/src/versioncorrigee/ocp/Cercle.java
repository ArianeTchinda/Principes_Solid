package src.versioncorrigee.ocp;


public class Cercle implements shapeOcp {
    private double radius;

    public Cercle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }
}