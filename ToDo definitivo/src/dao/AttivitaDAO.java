package dao;

import java.sql.SQLException;
import java.util.ArrayList;

/**
 * The interface Attivita dao.
 */
public interface AttivitaDAO {
    /**
     * Aggiungi attività query.
     *
     * @param text      the text
     * @param parseInt  the parse int
     * @param parseInt1 the parse int 1
     * @throws SQLException the sql exception
     */
    public void AggiungiAttivitàQuery(String text, int parseInt, int parseInt1) throws SQLException;

    /**
     * Rimuovi attivita query.
     *
     * @param text the text
     * @throws SQLException the sql exception
     */
    public void RimuoviAttivitaQuery(String text) throws SQLException;

    /**
     * Set attivita query.
     *
     * @param b        the b
     * @param parseInt the parse int
     * @throws SQLException the sql exception
     */
    public void SetAttivitaQuery(boolean b, int parseInt) throws SQLException;

    /**
     * Aggiorna gui query array list.
     *
     * @param id      the id
     * @param lista   the lista
     * @param results the results
     * @return the array list
     * @throws SQLException the sql exception
     */
    public ArrayList<Integer> AggiornaGUIQuery(int id, ArrayList<String> lista, ArrayList<Integer> results) throws SQLException;
}
