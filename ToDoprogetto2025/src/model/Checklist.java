package model;
import java.util.ArrayList;

/**
 * The type Checklist.
 */
public class Checklist {
    private ArrayList<Attività> Attivitalist =new ArrayList<>();

    /**
     * Aggiungi attività.
     *
     * @param name the name
     */
    public void AggiungiAttività(String name){
        Attività a= new Attività(name);
        Attivitalist.add(a);
    }

    /**
     * Stampa checklist string.
     *
     * @return the string
     */
    public String StampaChecklist() {
        return Attivitalist.getLast().GetNome();
    }

    /**
     * Gets .
     *
     * @return the
     */
    public ArrayList<Attività> getlist() {
        return Attivitalist;
    }

    /**
     * Is checklist complete boolean.
     *
     * @return the boolean
     */
    public boolean isChecklistComplete(){
        int check=0;
        for(Attività b: Attivitalist){
            if(b.GetStato())
                check++;
        }
        if(check== Attivitalist.size())
            return true;
        return false;
    }
}