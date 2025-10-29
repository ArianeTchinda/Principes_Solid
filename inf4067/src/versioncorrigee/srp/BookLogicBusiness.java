package src.versioncorrigee.srp;

public class BookLogicBusiness {
    
    public void emprunter(BookSRP book, String lecteur) {
        System.out.println("\nEmprunt du livre '" + book.getTitle() + "' par " + lecteur);
    }
}
