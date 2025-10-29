package src.versioncorrigee.dip;

public class Main {
     public static void main(String[] args) {
        OrderProcessor mysqlProc = new OrderProcessor(new MySQLDatabase());
        mysqlProc.processOrder("Order #123");

        OrderProcessor mongoProc = new OrderProcessor(new MongoDBDatabase());
        mongoProc.processOrder("Order #124");
    }
}
