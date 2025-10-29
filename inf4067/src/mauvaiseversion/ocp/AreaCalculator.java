package src.mauvaiseversion.ocp;

public class AreaCalculator {

    public double calculate(Shape shape) {
        if (shape.type.equals("Rectangle")) {
            Rectangle r = (Rectangle) shape;
            return r.width * r.height;
        } else if (shape.type.equals("Circle")) {
            Cercle c = (Cercle) shape;
            return Math.PI * c.radius * c.radius;
        }
        return 0;
    }
}