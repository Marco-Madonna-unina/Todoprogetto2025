package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * The type Connessione database.
 */
public class ConnessioneDatabase {
    private static ConnessioneDatabase instance;
    private Connection connection;
    private String nome = "postgres";
    private String password = "progettouni2025";
    private String url = "jdbc:postgresql://localhost:5432/Progettouni2025";
    private String driver = "org.postgresql.Driver";

    private ConnessioneDatabase() throws SQLException {
        try {
            Class.forName(driver);
            connection = DriverManager.getConnection(url, nome, password);
            if(connection == null) {
                throw new SQLException("Connessione null dopo DriverManager.getConnection");
            }
        } catch (ClassNotFoundException ex) {
            System.out.println("Driver non trovato: " + ex.getMessage());
            ex.printStackTrace();
        } catch (SQLException ex) {
            System.out.println("Errore durante connessione al DB: " + ex.getMessage());
            throw ex;
        }
    }

    /**
     * Gets instance.
     *
     * @return the instance
     * @throws SQLException the sql exception
     */
    public static ConnessioneDatabase getInstance() throws SQLException {
        if (instance == null || instance.connection == null || instance.connection.isClosed()) {
            instance = new ConnessioneDatabase();
        }
        return instance;
    }

    /**
     * Gets connection.
     *
     * @return the connection
     */
    public Connection getConnection() {
        return connection;
    }
}
