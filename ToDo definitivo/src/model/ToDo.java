package model;


import java.awt.Color;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * The type To do.
 */
public class ToDo {
    private int ordine;
    private int idToDo;
    private String titolo;
    private String descrizione;
    private LocalDate scadenza;
    private Color sfondo;
    private byte[] immagine;
    private String link;
    private List<String> condivisione;
    private boolean completato;
    private Checklist checklist;
    private int idutente;
    private int id;
    private String categoria;


    /**
     * Crea checklist.
     */
    public void creaChecklist() {
        this.checklist = new Checklist();
    }


    /**
     * Instantiates a new To do.
     *
     * @param titolo    the titolo
     * @param utenteid  the utenteid
     * @param categoria the categoria
     */
    public ToDo(String titolo, int utenteid, String categoria) {



        this.titolo = titolo;
        this.descrizione = "";
        this.scadenza = null;
        this.sfondo = Color.WHITE;
        this.immagine = null;
        this.link = null;
        this.condivisione = new ArrayList<>();
        this.completato = false;
        this.idutente= utenteid;
        this.categoria = categoria;

    }

    /**
     * Instantiates a new To do.
     */
    public ToDo() {

    }

    /**
     * Gets id to do.
     *
     * @return the id to do
     */
    public int getIdToDo() {
        return idToDo;
    }

    /**
     * Sets id to do.
     *
     * @param idToDo the id to do
     */
    public void setIdToDo(int idToDo) {
        this.idToDo = idToDo;
    }


    /**
     * Gets checklist.
     *
     * @return the checklist
     */
    public Checklist getChecklist() {

        if (this.checklist == null) {

            this.checklist = new Checklist();
        }
        return checklist;
    }

    /**
     * Sets checklist.
     *
     * @param checklist the checklist
     */
    public void setChecklist(Checklist checklist) {
        this.checklist = checklist;
    }


    /**
     * Gets scadenza.
     *
     * @return the scadenza
     */
    public LocalDate getScadenza() {
        return scadenza;
    }

    /**
     * Sets scadenza.
     *
     * @param scadenza the scadenza
     */
    public void setScadenza(LocalDate scadenza) {
        this.scadenza = scadenza;
    }

    /**
     * Gets sfondo.
     *
     * @return the sfondo
     */
    public Color getSfondo() {
        return sfondo;
    }

    /**
     * Sets sfondo.
     *
     * @param sfondo the sfondo
     */
    public void setSfondo(Color sfondo) {
        this.sfondo = sfondo;
    }

    /**
     * Get immagine byte [ ].
     *
     * @return the byte [ ]
     */
    public byte[] getImmagine() {
        return immagine;
    }

    /**
     * Sets immagine.
     *
     * @param immagine the immagine
     */
    public void setImmagine(byte[] immagine) {
        this.immagine = immagine;
    }

    /**
     * Gets link.
     *
     * @return the link
     */
    public String getLink() {
        return link;
    }

    /**
     * Sets link.
     *
     * @param link the link
     */
    public void setLink(String link) {
        this.link = link;
    }

    /**
     * Gets condivisione.
     *
     * @return the condivisione
     */
    public List<String> getCondivisione() {
        return condivisione;
    }

    /**
     * Sets condivisione.
     *
     * @param condivisione the condivisione
     */
    public void setCondivisione(List<String> condivisione) {
        this.condivisione = condivisione;
    }

    /**
     * Is completato boolean.
     *
     * @return the boolean
     */
    public boolean isCompletato() {
        return completato;
    }

    /**
     * Sets completato.
     *
     * @param completato the completato
     */
    public void setCompletato(boolean completato) {
        this.completato = completato;
    }


    /**
     * Gets id utente.
     *
     * @return the id utente
     */
    public int getIdUtente() {
        return idutente;
    }

    /**
     * Sets id utente.
     *
     * @param idUtente the id utente
     */
    public void setIdUtente(int idUtente) {

        this.idutente = idUtente;
    }

    /**
     * Instantiates a new To do.
     *
     * @param id          the id
     * @param titolo      the titolo
     * @param descrizione the descrizione
     * @param categoria   the categoria
     */
    public ToDo(int id, String titolo, String descrizione, String categoria) {
        this.idToDo = id;
        this.id = id;
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.categoria = categoria;
    }

    /**
     * Gets id.
     *
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * Sets id.
     *
     * @param id the id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets titolo.
     *
     * @return the titolo
     */
    public String getTitolo() {
        return titolo;
    }

    /**
     * Sets titolo.
     *
     * @param titolo the titolo
     */
    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    /**
     * Gets descrizione.
     *
     * @return the descrizione
     */
    public String getDescrizione() {
        return descrizione;
    }

    /**
     * Sets descrizione.
     *
     * @param descrizione the descrizione
     */
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    /**
     * Gets categoria.
     *
     * @return the categoria
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Sets categoria.
     *
     * @param categoria the categoria
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     * Gets ordine.
     *
     * @return the ordine
     */
    public int getOrdine() {
        return ordine;
    }

    /**
     * Sets ordine.
     *
     * @param ordine the ordine
     */
    public void setOrdine(int ordine) {
        this.ordine = ordine;
    }
}
