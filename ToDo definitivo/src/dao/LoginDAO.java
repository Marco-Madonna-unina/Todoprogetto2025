package dao;

import model.Utente;

import java.sql.SQLException;

/**
 * The interface Login dao.
 */
public interface LoginDAO {
    /**
     * Register boolean.
     *
     * @param username the username
     * @param password the password
     * @return the boolean
     */
    boolean register(String username, String password);

    /**
     * Login utente.
     *
     * @param username the username
     * @param password the password
     * @return the utente
     * @throws SQLException the sql exception
     */
    Utente login(String username, String password) throws SQLException;
    }

