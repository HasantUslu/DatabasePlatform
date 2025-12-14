public class Main {
    public static void main(String[] args) {
        /*        
        DatabaseConnector mySQLDBConnector = new MySQLDatabaseConnector(new MySQLConnection());
        mySQLDBConnector.connect();
        mySQLDBConnector.executeQuery("SELECT * FROM tbl.Users");
        */
        DatabaseConnector postgreDBConnector = new PostgreSQLConnector(new PostgreConnection());
        postgreDBConnector.connect();
        postgreDBConnector.executeQuery("SELECT * FROM tbl.Users ");
    }
}
