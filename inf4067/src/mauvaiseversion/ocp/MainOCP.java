package src.mauvaiseversion.ocp;

public class MainOCP {
        public static void main(String[] args) {
        AreaCalculator calc = new AreaCalculator();
        System.out.println("Aire du rectangle: " + calc.calculate(new Rectangle(4, 5)));
        System.out.println("Aire du cercle: " + calc.calculate(new Cercle(3)));
    }
}
