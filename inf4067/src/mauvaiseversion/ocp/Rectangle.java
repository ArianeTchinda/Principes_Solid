package src.mauvaiseversion.ocp;

public class Rectangle extends Shape  {
    public double width;
    public double height;

    public Rectangle(double width, double height) {
        this.type = "Rectangle";
        this.width = width;
        this.height = height;
    }
}
