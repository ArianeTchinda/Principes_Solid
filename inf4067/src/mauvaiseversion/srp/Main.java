package src.mauvaiseversion.srp;

public class Main {
    public static void main(String[] args) {
        Book bad = new Book("Le Petit Prince", "Antoine de Saint-Exupéry", "Contenu...");
        bad.printToScreen();
        bad.emprunter("Alice");
        bad.saveToFile("lepetitprince.txt");
    
    }
}