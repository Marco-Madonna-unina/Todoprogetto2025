package implementazioneDAO;

import java.sql.PreparedStatement;
import database.ConnessioneDatabase;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * The type Attivita implementazione dao.
 */
public class AttivitaImplementazioneDAO implements dao.AttivitaDAO {

    private Connection connection;

    /**
     * Instantiates a new Attivita implementazione dao.
     */
    public AttivitaImplementazioneDAO() {
        try {
            connection = ConnessioneDatabase.getInstance().getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void AggiungiAttivitàQuery(String text, int parseInt, int parseInt1) throws SQLException {
        PreparedStatement addAttivitaPS= connection.prepareStatement("INSERT INTO \"Attivita\"" +"(\"nomeattivita\", \"idappartenenza\", \"posizionechecklist\")"+"VALUES('"+text+"',"+parseInt+","+parseInt1+");");
        addAttivitaPS.executeUpdate();
        connection.close();
    }

    @Override
    public void RimuoviAttivitaQuery(String text) throws SQLException{
        PreparedStatement removeAttivitaPS= connection.prepareStatement("DELETE FROM \"Attivita\" WHERE \"nomeattivita\"='" + text + "'");
        removeAttivitaPS.executeUpdate();
        connection.close();
    }

    @Override
    public void SetAttivitaQuery(boolean b, int parseInt) throws SQLException{
        if(b){
            PreparedStatement setAttivitaPS= connection.prepareStatement("UPDATE \"Attivita\" SET \"statoattivita\" = 1 WHERE \"posizionechecklist\" = " + parseInt + ";");
            setAttivitaPS.executeUpdate();
            connection.close();
        }
        else{
            PreparedStatement setAttivitaPS= connection.prepareStatement("UPDATE \"Attivita\" SET \"statoattivita\" = 0 WHERE \"posizionechecklist\" = " + parseInt + ";");
            setAttivitaPS.executeUpdate();
            connection.close();
        }
    }

    @Override
    public ArrayList<Integer> AggiornaGUIQuery(int id, ArrayList<String> lista, ArrayList<Integer> results) throws SQLException{
        lista.clear();
        results = new ArrayList<>();
        PreparedStatement updateGUIPS=connection.prepareStatement("SELECT \"nomeattivita\", \"statoattivita\" FROM \"Attivita\" WHERE \"idappartenenza\"='" + id + "' ORDER BY \"posizionechecklist\";");
        ResultSet rs=updateGUIPS.executeQuery();
        while(rs.next()){
            lista.add(rs.getString("nomeattivita"));
            results.add(rs.getInt("statoattivita"));
        }
        connection.close();
        return results;
    }

}


