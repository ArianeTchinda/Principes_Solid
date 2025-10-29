package src.versioncorrigee.dip;

public class MongoDBDatabase implements Database {
    public void save(String data) {
        System.out.println("Saving to MongoDB database: " + data);
    }
}