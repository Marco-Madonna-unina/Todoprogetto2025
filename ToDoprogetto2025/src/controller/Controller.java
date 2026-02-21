package controller;

import dao.LoginDAO;
import implementazioneDAO.AttivitaImplementazioneDAO;
import implementazioneDAO.LoginImplementazionePostgresDAO;
import implementazioneDAO.ToDoImplementazioneDAO;
import dao.ToDoDAO;
import model.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import java.time.LocalDate;

/**
 * The type Controller.
 */
public class Controller {
    private String usernameLoggato;
    private ArrayList<String> ListaAttività = new ArrayList<>();
    private ArrayList<Integer> results;
    private LoginDAO loginDAO;
    private ToDoDAO toDoDAO;
    private ToDo todo;
    private int utenteId;

    /**
     * Instantiates a new Controller.
     */
    public Controller() {
    this.loginDAO = new LoginImplementazionePostgresDAO();
    this.toDoDAO = new ToDoImplementazioneDAO();
}

    /**
     * Passa to do.
     *
     * @param t the t
     */
    public void passaToDo(ToDo t){
        if (t == null)
            return;
        this.todo = t;
        ListaAttività.clear();
        if (this.todo.getChecklist() != null && this.todo.getChecklist().getlist() != null) {
                for(Attività s : this.todo.getChecklist().getlist()){
                    if (s != null) {
                        ListaAttività.add(s.GetNome());
                    }
                }
        }
    }

    /**
     * Aggiorna to do.
     *
     * @param t the t
     */
    public void AggiornaToDo(ToDo t){
        t.setChecklist(todo.getChecklist());
        t.setCompletato(false);
        modificaTodo(t);
    }

    /**
     * Get to do to do.
     *
     * @return the to do
     */
    public ToDo GetToDo(){
        return todo;
    }

    /**
     * Get lista list.
     *
     * @return the list
     */
    public List<String> GetLista(){
        return ListaAttività;
    }

    /**
     * Get nome string.
     *
     * @return the string
     */
    public String GetNome(){
        return todo.getTitolo();
    }

    /**
     * Add attività.
     *
     * @param name the name
     * @throws SQLException the sql exception
     */
    public void AddAttività(String name) throws SQLException {
        AttivitaImplementazioneDAO AttivitaDAO= new AttivitaImplementazioneDAO();
        ListaAttività.add(name);
        AttivitaDAO.AggiungiAttivitàQuery(name, todo.getIdToDo(), ListaAttività.indexOf(name));
        todo.getChecklist().AggiungiAttività(name);
    }

    /**
     * Rimuovi attività.
     *
     * @param name the name
     * @throws SQLException the sql exception
     */
    public void RimuoviAttività(String name) throws SQLException {
        AttivitaImplementazioneDAO AttivitaDAO= new AttivitaImplementazioneDAO();
        AttivitaDAO.RimuoviAttivitaQuery(name);
        todo.getChecklist().getlist().remove(ListaAttività.indexOf(name));
        ListaAttività.remove(name);
    }

    /**
     * Completa attivita.
     *
     * @param name     the name
     * @param complete the complete
     * @throws SQLException the sql exception
     */
    public void CompletaAttivita(String name, boolean complete) throws SQLException {
        AttivitaImplementazioneDAO AttivitaDAO= new AttivitaImplementazioneDAO();
        AttivitaDAO.SetAttivitaQuery(complete , ListaAttività.indexOf(name));
        todo.getChecklist().getlist().get(ListaAttività.indexOf(name)).StatoAttività(complete);
    }

    /**
     * Aggiorna gui.
     *
     * @param id the id
     * @throws SQLException the sql exception
     */
    public void aggiornaGUI(int id) throws SQLException {
        AttivitaImplementazioneDAO AttivitaDAO= new AttivitaImplementazioneDAO();
        results=AttivitaDAO.AggiornaGUIQuery(id, ListaAttività, results);
        for(String s : ListaAttività){
            todo.getChecklist().AggiungiAttività(s);
            if(results.get(ListaAttività.indexOf(s))==1)
                todo.getChecklist().getlist().getLast().StatoAttività(true);
        }
    }

    /**
     * Gets due date as string.
     *
     * @return the due date as string
     */
    public String getDueDateAsString() {
        if (todo != null && todo.getScadenza() != null) {
            return todo.getScadenza().toString();
        }
        return "";
    }

    /**
     * Gets id to do.
     *
     * @return the id to do
     */
    public int getIdToDo() {
        return todo.getIdToDo();
    }

    /**
     * Gets title.
     *
     * @return the title
     */
    public String getTitle() {
        return todo.getTitolo();
    }

    /**
     * Sets title.
     *
     * @param title the title
     */
    public void setTitle(String title) {
        todo.setTitolo(title);
    }

    /**
     * Sets description.
     *
     * @param description the description
     */
    public void setDescription(String description) {
        todo.setDescrizione(description);
    }

    /**
     * Gets due date.
     *
     * @return the due date
     */
    public LocalDate getDueDate() {
        return todo.getScadenza();
    }

    /**
     * Sets due date.
     *
     * @param dueDate the due date
     */
    public void setDueDate(LocalDate dueDate) {
        todo.setScadenza(dueDate);
    }

    /**
     * Gets background color.
     *
     * @return the background color
     */
    public Color getBackgroundColor() {
        return todo.getSfondo();
    }

    /**
     * Sets background color.
     *
     * @param color the color
     */
    public void setBackgroundColor(Color color) {
        todo.setSfondo(color);
    }

    /**
     * Sets image path.
     *
     * @param path the path
     */
    public void setImagePath(byte[] path) {
        todo.setImmagine(path);
    }

    /**
     * Sets link.
     *
     * @param link the link
     */
    public void setLink(String link) {
        todo.setLink(link);
    }

    /**
     * Gets shared users.
     *
     * @return the shared users
     */
    public List<String> getSharedUsers() {
        return todo.getCondivisione();
    }

    /**
     * Sets shared users.
     *
     * @param users the users
     */
    public void setSharedUsers(List<String> users) {
        todo.setCondivisione(users);
    }

    /**
     * Is completed boolean.
     *
     * @return the boolean
     */
    public boolean isCompleted() {
        return todo.isCompletato();
    }

    /**
     * Sets completed.
     *
     * @param completed the completed
     */
    public void setCompleted(boolean completed) {
        todo.setCompletato(completed);
    }

    /**
     * Gets categoria.
     *
     * @return the categoria
     */
    public String getCategoria () {
        return todo.getCategoria();
    }

    /**
     * Salva to dodb boolean.
     *
     * @param categoria the categoria
     * @return the boolean
     */
    public boolean salvaToDodb(String categoria){
        if (todo.getScadenza() != null && todo.getScadenza().isBefore(LocalDate.now())) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Data impossibile da inserire!",
                    "Errore Scadenza",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (todo.getIdToDo() == 0) {
            ToDo salvato = toDoDAO.insertToDo(categoria, todo);
            if (salvato != null) {
                this.todo.setIdToDo(salvato.getIdToDo());
                return true;
            }
        } else {
            toDoDAO.updateToDo(todo);
            return true;
        }
        return false;
    }

    /**
     * Get to do by id to do.
     *
     * @param idToDo the id to do
     * @return the to do
     */
    public ToDo getToDoById(int idToDo){
        return toDoDAO.getToDoById(idToDo);
    }

    /**
     * Getutente id int.
     *
     * @return the int
     */
    public int GetutenteID(){
    return utenteId;
    }

    /**
     * Autentica boolean.
     *
     * @param username the username
     * @param password the password
     * @return the boolean
     */
    public boolean autentica(String username, String password) {
        try {
            Utente utenteTrovato = loginDAO.login(username, password);
            if (utenteTrovato != null) {
                this.utenteId = utenteTrovato.getId();
                this.usernameLoggato = username;
                return true;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Recupera todo per bacheca list.
     *
     * @param nomeBacheca the nome bacheca
     * @param utenteid    the utenteid
     * @return the list
     */
    public List<ToDo> recuperaTodoPerBacheca(String nomeBacheca, int utenteid) {
        return toDoDAO.getTodosByBacheca(nomeBacheca, utenteid, this.usernameLoggato);
    }

    /**
     * Elimina todo boolean.
     *
     * @param idTodo the id todo
     * @return the boolean
     */
    public boolean eliminaTodo(int idTodo) {
        if (isUtenteAutore()) {
            return toDoDAO.eliminaTodo(idTodo);
        } else
            return false;

    }

    /**
     * Modifica todo boolean.
     *
     * @param todoModificato the todo modificato
     * @return the boolean
     */
    public boolean modificaTodo(ToDo todoModificato) {
        return toDoDAO.modificaTodo(todoModificato);
    }

    /**
     * Registra utente boolean.
     *
     * @param username the username
     * @param password the password
     * @return the boolean
     */
    public boolean registraUtente(String username, String password) {
        if(username.isEmpty() || password.isEmpty()) return false;
        return loginDAO.register(username, password);
    }

    /**
     * Sposta todo boolean.
     *
     * @param id           the id
     * @param nuovaBacheca the nuova bacheca
     * @return the boolean
     */
    public boolean spostaTodo(int id, String nuovaBacheca) {
        return toDoDAO.spostaTodo(id, nuovaBacheca);
    }

    /**
     * Elimina bacheca boolean.
     *
     * @param categoria the categoria
     * @param utenteid  the utenteid
     * @return the boolean
     */
    public boolean eliminaBacheca(String categoria, int utenteid) {
        toDoDAO.eliminaTuttiTodoDiBacheca(categoria, utenteid);
        return toDoDAO.eliminaBachecaDb(categoria, utenteid);
    }

    /**
     * Modifica bacheca boolean.
     *
     * @param vecchia  the vecchia
     * @param nuova    the nuova
     * @param utenteid the utenteid
     * @return the boolean
     */
    public boolean modificaBacheca(String vecchia, String nuova, int utenteid) {
        return toDoDAO.rinominaCategoria(vecchia, nuova, utenteid);
    }

    /**
     * Gets bacheche.
     *
     * @param utenteid the utenteid
     * @return the bacheche
     */
    public List<String> getBacheche(int utenteid) {
        return toDoDAO.getBachecheUtente(utenteid);
    }

    /**
     * Aggiungi bacheca db boolean.
     *
     * @param nome     the nome
     * @param utenteid the utenteid
     * @return the boolean
     */
    public boolean aggiungiBachecaDB(String nome, int utenteid) {
        return toDoDAO.aggiungiBacheca(nome, utenteid);
    }

    /**
     * Is utente autore boolean.
     *
     * @return the boolean
     */
    public boolean isUtenteAutore() {
        if (todo == null) return false;
        return this.utenteId == todo.getIdUtente();
    }

    /**
     * Gets to do autore id.
     *
     * @return the to do autore id
     */
    public int getToDoAutoreId() {
        return todo.getIdUtente();
    }

    /**
     * Gets username loggato.
     *
     * @return the username loggato
     */
    public String getUsernameLoggato() {
        return usernameLoggato;
    }

    /**
     * Gets to dos by name db.
     *
     * @param nomeBacheca the nome bacheca
     * @param utenteid    the utenteid
     * @param titolo      the titolo
     * @return the to dos by name db
     */
    public List<ToDo> getToDosByNameDB(String nomeBacheca, int utenteid, String titolo) {
        ArrayList<ToDo> risultati = toDoDAO.getToDosByName(nomeBacheca, utenteid, titolo);
        if (risultati == null) {
            return new ArrayList<>();
        }
        return risultati;
    }

    /**
     * Gets descrizione bacheca db.
     *
     * @param nomeBacheca the nome bacheca
     * @param utenteid    the utenteid
     * @return the descrizione bacheca db
     */
    public String getDescrizioneBachecaDB(String nomeBacheca, int utenteid) {return toDoDAO.getDescrizioneBacheca(nomeBacheca, utenteid);}

    /**
     * Add descrizione bacheca db.
     *
     * @param nomeBacheca the nome bacheca
     * @param utenteid    the utenteid
     * @param descrizione the descrizione
     */
    public void addDescrizioneBachecaDB(String nomeBacheca, int utenteid, String descrizione) {
        toDoDAO.addDescrizioneBacheca(nomeBacheca, utenteid, descrizione);
    }

    /**
     * Scambia ordine db boolean.
     *
     * @param idCorrente          the id corrente
     * @param nuovoOrdineCorrente the nuovo ordine corrente
     * @param idAltro             the id altro
     * @param nuovoOrdineAltro    the nuovo ordine altro
     * @return the boolean
     */
    public boolean scambiaOrdineDB(int idCorrente, int nuovoOrdineCorrente, int idAltro, int nuovoOrdineAltro) {
        return toDoDAO.scambiaOrdine(idCorrente, nuovoOrdineCorrente, idAltro, nuovoOrdineAltro);
    }

}
