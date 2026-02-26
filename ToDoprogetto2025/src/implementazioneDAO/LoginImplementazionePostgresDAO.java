package implementazioneDAO;

import database.ConnessioneDatabase;
import model.Utente;
import dao.LoginDAO;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 * The type Login implementazione postgres dao.
 */
public class LoginImplementazionePostgresDAO implements LoginDAO {

    private Connection conn;

    @Override
    public Utente login(String username, String password) {
        String sql = "SELECT * FROM Utenti WHERE utente_username = ? AND password = ?";

        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Utente(rs.getString("utente_username"), rs.getString("password"), rs.getInt("id"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean register(String username, String password) {
        String sql = "INSERT INTO utenti (utente_username, password) VALUES (?, ?)";

        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            int righe = ps.executeUpdate();
            return righe > 0;

        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                JOptionPane.showMessageDialog(null,
                        "Lo username '" + username + "' è già occupato. Scegline un altro!",
                        "Errore Registrazione",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                e.printStackTrace();
            }
            return false;
        }
    }
}