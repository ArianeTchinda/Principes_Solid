package src.versioncorrigee.ocp;

public class Main {
       public static void main(String[] args) {
        AreaCalculator calc = new AreaCalculator();
        System.out.println("Rectangle area: " + calc.calculate(new Rectangle(4, 5)));
        System.out.println("Circle area: " + calc.calculate(new Cercle(3)));
    }
}
