package src.versioncorrigee.dip;

public class MySQLDatabase implements Database {
    public void save(String data) {
        System.out.println("Saving to MySQL database: " + data);
    }
}
