package model;

/**
 * The type Attività.
 */
public class Attività {
    private String NomeAttività;

    /**
     * Instantiates a new Attività.
     *
     * @param name the name
     */
    public Attività(String name) {NomeAttività=name;}
    private boolean SetAttività=false;

    /**
     * Stato attività boolean.
     *
     * @param stato the stato
     * @return the boolean
     */
    public boolean StatoAttività(boolean stato){
        SetAttività=stato;
        return true;
    }

    /**
     * Get nome string.
     *
     * @return the string
     */
    public String GetNome (){
        return NomeAttività;
    }

    /**
     * Get stato boolean.
     *
     * @return the boolean
     */
    public boolean GetStato(){
        return SetAttività;
    }
}