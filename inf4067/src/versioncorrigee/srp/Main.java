package src.versioncorrigee.srp;

public class Main {
     public static void main(String[] args) {
        BookSRP book = new BookSRP("Le Petit Prince", "Antoine de Saint-Exupéry", "Contenu...");
        BookPrinter printer = new BookPrinter();
        BookLogicBusiness logic = new BookLogicBusiness();
        BookSaver persistence = new BookSaver();

        // utilisation
        printer.printToScreen(book);
        printer.printToHTML(book);

        logic.emprunter(book, "Alice");
      

        persistence.saveToFile(book, "lepetitprince.txt");
    }
}
