package dao;
import model.ToDo;

import java.util.ArrayList;
import java.util.List;


/**
 * The interface To do dao.
 */
public interface ToDoDAO {

    /**
     * Insert to do to do.
     *
     * @param nomeBacheca the id bacheca
     * @param todo        the todo
     * @return the to do
     */
    ToDo insertToDo(String nomeBacheca, ToDo todo);

    /**
     * Gets to do by id.
     *
     * @param idToDo the id to do
     * @return the to do by id
     */
    ToDo getToDoById(int idToDo);

    /**
     * Update to do.
     *
     * @param todo the todo
     */
    void updateToDo(ToDo todo);

    /**
     * Gets todos by bacheca.
     *
     * @param categoria       the categoria
     * @param utenteid        the utenteid
     * @param usernameLoggato the username loggato
     * @return the todos by bacheca
     */
    List<ToDo> getTodosByBacheca(String categoria, int utenteid, String usernameLoggato);

    /**
     * Elimina todo boolean.
     *
     * @param id the id
     * @return the boolean
     */
    boolean eliminaTodo(int id);

    /**
     * Modifica todo boolean.
     *
     * @param todo the todo
     * @return the boolean
     */
    boolean modificaTodo(ToDo todo);

    /**
     * Sposta todo boolean.
     *
     * @param id             the id
     * @param nuovaCategoria the nuova categoria
     * @return the boolean
     */
    boolean spostaTodo(int id, String nuovaCategoria);

    /**
     * Elimina tutti todo di bacheca.
     *
     * @param categoria the categoria
     * @param utenteid  the utenteid
     */
    void eliminaTuttiTodoDiBacheca(String categoria, int utenteid);

    /**
     * Rinomina categoria boolean.
     *
     * @param vecchiaCategoria the vecchia categoria
     * @param nuovaCategoria   the nuova categoria
     * @param utenteid         the utenteid
     * @return the boolean
     */
    boolean rinominaCategoria(String vecchiaCategoria, String nuovaCategoria, int utenteid);

    /**
     * Gets bacheche utente.
     *
     * @param utenteid the utenteid
     * @return the bacheche utente
     */
    List<String> getBachecheUtente(int utenteid);

    /**
     * Aggiungi bacheca boolean.
     *
     * @param nomeBacheca the nome bacheca
     * @param utenteid    the utenteid
     * @return the boolean
     */
    boolean aggiungiBacheca(String nomeBacheca, int utenteid);

    /**
     * Elimina bacheca db boolean.
     *
     * @param nomeBacheca the nome bacheca
     * @param utenteid    the utenteid
     * @return the boolean
     */
    boolean eliminaBachecaDb(String nomeBacheca, int utenteid);

    /**
     * Add descrizione bacheca.
     *
     * @param nomeBacheca the nome bacheca
     * @param utenteid    the utenteid
     * @param descrizione the descrizione
     */
    void addDescrizioneBacheca(String nomeBacheca, int utenteid, String descrizione);

    /**
     * Gets descrizione bacheca.
     *
     * @param nomeBacheca the nome bacheca
     * @param utenteid    the utenteid
     * @return the descrizione bacheca
     */
    String getDescrizioneBacheca(String nomeBacheca, int utenteid);

    /**
     * Gets to dos by name.
     *
     * @param nomeBacheca the nome bacheca
     * @param utenteid    the utenteid
     * @param titolo      the titolo
     * @return the to dos by name
     */
    ArrayList<ToDo> getToDosByName(String nomeBacheca, int utenteid, String titolo);

    /**
     * Scambia ordine boolean.
     *
     * @param idCorrente          the id corrente
     * @param nuovoOrdineCorrente the nuovo ordine corrente
     * @param idAltro             the id altro
     * @param nuovoOrdineAltro    the nuovo ordine altro
     * @return the boolean
     */
    boolean scambiaOrdine(int idCorrente, int nuovoOrdineCorrente, int idAltro, int nuovoOrdineAltro);
}
