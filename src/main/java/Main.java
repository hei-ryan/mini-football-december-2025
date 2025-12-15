import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        DBConnection dbConnection = new DBConnection();
        Connection connection = dbConnection.getConnection();

        System.out.println("Connected to the database" + connection);

        dbConnection.close(connection);
    }
}
