package src.mauvaiseversion.lsp;

public class Main {
     public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.setWidth(5);
        r.setHeight(4);
        System.out.println("Aire du rectangle (Resultat Attendu 20): " + r.getArea());

        Rectangle s = new Square();
        s.setWidth(5);
        s.setHeight(4);
        System.out.println("Aire du carré comme rectangle  (Résultat attendu 20, résultat obtenu): " + s.getArea());
    }
}
