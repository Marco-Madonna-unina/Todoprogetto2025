package model;

/**
 * The type Utente.
 */
public class Utente{
    private int id;
    private String username;
    private String password;

    /**
     * Instantiates a new Utente.
     *
     * @param username the username
     * @param password the password
     * @param id       the id
     */
    public Utente(String username, String password, int id) {
        this.username = username;
        this.password = password;
        this.id = id;
    }

    /**
     * Gets id.
     *
     * @return the id
     */
    public int getId() {
        return id;
    }
}
