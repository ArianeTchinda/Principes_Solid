package src.versioncorrigee.dip;

public class OrderProcessor {
    private final Database database;

    public OrderProcessor(Database database) {
        this.database = database;
    }

    public void processOrder(String order) {
        System.out.println("Processing order: " + order);
        database.save(order);
    }
}

