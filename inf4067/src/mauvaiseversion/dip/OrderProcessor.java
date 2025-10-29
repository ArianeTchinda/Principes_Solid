package src.mauvaiseversion.dip;

public class OrderProcessor {
    private MySQLDatabase db = new MySQLDatabase();

    public void processOrder(String order) {
        System.out.println("Processing order: " + order);
        db.save(order);
    }
}