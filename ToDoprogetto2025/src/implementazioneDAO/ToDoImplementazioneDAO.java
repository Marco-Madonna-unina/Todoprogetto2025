package implementazioneDAO;

import java.sql.*;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import dao.ToDoDAO;
import database.ConnessioneDatabase;
import model.ToDo;

/**
 * The type To do implementazione dao.
 */
public class ToDoImplementazioneDAO implements ToDoDAO {
    private Connection connection;

    /**
     * Instantiates a new To do implementazione dao.
     */
    public ToDoImplementazioneDAO() {
        try {
            connection = ConnessioneDatabase.getInstance().getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public ToDo getToDoById(int idToDo) {
        String sql = "SELECT id_todo, categoria, titolo, descrizione, completato, sfondo, condivisione, immagine, link, idutente, scadenza, ordine_visualizzazione FROM \"ToDo\" WHERE id_todo = ?";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idToDo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ToDo todo = new ToDo();
                todo.setIdToDo(rs.getInt("id_todo"));
                todo.setCategoria(rs.getString("categoria"));
                todo.setIdUtente(rs.getInt("idutente"));
                todo.setTitolo(rs.getString("titolo"));
                todo.setDescrizione(rs.getString("descrizione"));
                todo.setCompletato(rs.getBoolean("completato"));
                todo.setLink(rs.getString("link"));
                todo.setImmagine(rs.getBytes("immagine"));
                Array array = rs.getArray("condivisione");

                if (array != null) {
                    String[] condivisioneArray = (String[]) array.getArray();
                    todo.setCondivisione(Arrays.asList(condivisioneArray));
                } else {
                    todo.setCondivisione(new ArrayList<>());
                }

                String coloreStringa = rs.getString("sfondo");
                if (coloreStringa != null) {
                    todo.setSfondo(Color.decode(coloreStringa));
                }

                Date sqlDate = rs.getDate("scadenza");
                if (sqlDate != null) {
                    todo.setScadenza(sqlDate.toLocalDate());
                }
                todo.setOrdine(rs.getInt("ordine_visualizzazione"));
                return todo;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public ToDo insertToDo(String categoria, ToDo todo) {
        String sql = "INSERT INTO \"ToDo\" (categoria, titolo, descrizione, completato, idutente, scadenza, sfondo, immagine, link, ordine_visualizzazione) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, (SELECT COALESCE(MAX(ordine_visualizzazione), 0) + 1 FROM \"ToDo\"))";

        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, categoria);
            ps.setString(2, todo.getTitolo());
            ps.setString(3, todo.getDescrizione());
            ps.setBoolean(4, todo.isCompletato());
            ps.setInt(5, todo.getIdUtente());

            ps.setDate(6, todo.getScadenza() != null ? Date.valueOf(todo.getScadenza()) : null);

            String hexColor = (todo.getSfondo() != null) ? String.format("#%06x", todo.getSfondo().getRGB() & 0xFFFFFF) : null;
            ps.setString(7, hexColor);

            ps.setBytes(8, todo.getImmagine());
            ps.setString(9, todo.getLink());

            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        todo.setIdToDo(generatedKeys.getInt(1));
                    }
                }
            }
            return todo;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void updateToDo(ToDo todo) {
        String sql = "UPDATE \"ToDo\" SET titolo = ?, descrizione = ?, completato = ?, sfondo = ?, immagine = ?, link = ?, scadenza = ?, condivisione = ? WHERE id_todo = ?";

        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, todo.getTitolo());
            ps.setString(2, todo.getDescrizione());
            ps.setBoolean(3, todo.isCompletato());
            String hexColor = (todo.getSfondo() != null) ? String.format("#%06x", todo.getSfondo().getRGB() & 0xFFFFFF) : null;
            ps.setString(4, hexColor);
            ps.setBytes(5, todo.getImmagine());
            ps.setString(6, todo.getLink());
            ps.setDate(7, todo.getScadenza() != null ? Date.valueOf(todo.getScadenza()) : null);

            List<String> lista = todo.getCondivisione() != null ? todo.getCondivisione() : new ArrayList<>();
            Array sqlArray = conn.createArrayOf("varchar", lista.toArray());
            ps.setArray(8, sqlArray);

            ps.setInt(9, todo.getIdToDo());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<ToDo> getTodosByBacheca(String categoria, int utenteid, String username) {
        List<ToDo> listaTodos = new ArrayList<>();

        String sql = "SELECT * FROM \"ToDo\" WHERE categoria = ? AND (idutente = ? OR ?::varchar = ANY(condivisione)) ORDER BY ordine_visualizzazione ASC";

        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoria);
            ps.setInt(2, utenteid);
            ps.setString(3, username);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ToDo t = new ToDo();
                t.setIdToDo(rs.getInt("id_todo"));
                t.setTitolo(rs.getString("titolo"));
                t.setDescrizione(rs.getString("descrizione"));
                t.setCategoria(rs.getString("categoria"));
                t.setCompletato(rs.getBoolean("completato"));
                t.setLink(rs.getString("link"));
                t.setImmagine(rs.getBytes("immagine"));
                t.setIdUtente(rs.getInt("idutente"));

                String col = rs.getString("sfondo");

                if (col != null) t.setSfondo(Color.decode(col));

                Date d = rs.getDate("scadenza");
                if (d != null) {
                    t.setScadenza(d.toLocalDate());
                }

                Array arr = rs.getArray("condivisione");
                if (arr != null) {
                    String[] partecipanti = (String[]) arr.getArray();
                    t.setCondivisione(new ArrayList<>(Arrays.asList(partecipanti)));
                } else {
                    t.setCondivisione(new ArrayList<>());
                }
                t.setOrdine(rs.getInt("ordine_visualizzazione"));
                listaTodos.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listaTodos;
    }

    @Override
    public boolean eliminaTodo(int id) {
        String sql = "DELETE FROM \"ToDo\" WHERE id_todo = ?";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int righe = ps.executeUpdate();
            return righe > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean modificaTodo(ToDo todo) {
        String sql = "UPDATE \"ToDo\" SET titolo = ?, descrizione = ? WHERE id_todo = ?";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, todo.getTitolo());
            ps.setString(2, todo.getDescrizione());
            ps.setInt(3, todo.getIdToDo());

            int righe = ps.executeUpdate();
            return righe > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean spostaTodo(int id, String nuovaCategoria) {
        String sql = "UPDATE \"ToDo\" SET categoria = ? WHERE id_todo = ?";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nuovaCategoria);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void eliminaTuttiTodoDiBacheca(String categoria, int utenteid) {
        String sql = "DELETE FROM \"ToDo\" WHERE categoria = ? AND idutente = ?";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoria);
            ps.setInt(2, utenteid);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean rinominaCategoria(String vecchiaCategoria, String nuovaCategoria, int utenteid) {
        Connection conn = null;
        boolean esito = false;
        String sqlBacheca = "UPDATE Bacheche SET nome_bacheca = ? WHERE nome_bacheca = ? AND id = ?";
        String sqlTodo = "UPDATE \"ToDo\" SET categoria = ? WHERE categoria = ? AND idutente = ?";

        try {
            conn = ConnessioneDatabase.getInstance().getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement psBacheca = conn.prepareStatement(sqlBacheca)) {
                psBacheca.setString(1, nuovaCategoria);
                psBacheca.setString(2, vecchiaCategoria);
                psBacheca.setInt(3, utenteid);
                psBacheca.executeUpdate();
            }
            try (PreparedStatement psTodo = conn.prepareStatement(sqlTodo)) {
                psTodo.setString(1, nuovaCategoria);
                psTodo.setString(2, vecchiaCategoria);
                psTodo.setInt(3, utenteid);
                psTodo.executeUpdate();
            }

            conn.commit();
            esito = true;

        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return esito;
    }

    @Override
    public List<String> getBachecheUtente(int utenteid) {
        List<String> bacheche = new ArrayList<>();
        String sql = "SELECT nome_bacheca FROM bacheche WHERE id = ?";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, utenteid);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                bacheche.add(rs.getString("nome_bacheca"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bacheche;
    }

    public boolean aggiungiBacheca(String nomeBacheca, int utenteid) {
        String sql = "INSERT INTO bacheche (id, nome_bacheca) VALUES (?, ?)";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, utenteid);
            ps.setString(2, nomeBacheca);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminaBachecaDb(String nomeBacheca, int utenteid) {
        String nomePulito = (nomeBacheca != null) ? nomeBacheca.trim() : "";

        String sql = "DELETE FROM bacheche WHERE nome_bacheca = ? AND id = ?";

        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nomePulito);
            ps.setInt(2, utenteid);

            int righeCancellate = ps.executeUpdate();

            return righeCancellate > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void addDescrizioneBacheca(String nomeBacheca, int utenteid, String descrizione) {
        String sql =  "UPDATE bacheche SET descrizione = ? WHERE id = ? AND nome_bacheca = ?";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, descrizione);
            ps.setInt(2, utenteid);
            ps.setString(3, nomeBacheca);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String getDescrizioneBacheca(String nomeBacheca, int utenteid) {
        String sql = "SELECT descrizione FROM bacheche WHERE id = ? AND nome_bacheca = ?";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, utenteid);
            ps.setString(2, nomeBacheca);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getString("descrizione") : null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public ArrayList<ToDo> getToDosByName(String nomeBacheca, int utenteid, String titolo) {
        ArrayList<ToDo> ToDosByName = new ArrayList<>();
        String sql = "SELECT * FROM \"ToDo\" WHERE categoria = ? AND idutente = ? AND (titolo ILIKE ? OR CAST(scadenza AS TEXT) LIKE ?) ORDER BY ordine_visualizzazione ASC";

        try (Connection conn = ConnessioneDatabase.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nomeBacheca);
            ps.setInt(2, utenteid);
            ps.setString(3, "%" + titolo + "%");
            ps.setString(4, "%" + titolo + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ToDo t = new ToDo();
                t.setIdToDo(rs.getInt("id_todo"));
                t.setTitolo(rs.getString("titolo"));
                t.setDescrizione(rs.getString("descrizione"));
                t.setCompletato(rs.getBoolean("completato"));
                java.sql.Date d = rs.getDate("scadenza");
                if (d != null) t.setScadenza(d.toLocalDate());
                t.setOrdine(rs.getInt("ordine_visualizzazione"));
                ToDosByName.add(t);
            }
            return ToDosByName;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public boolean scambiaOrdine(int id1, int ordine1, int id2, int ordine2) {
        String sql = "UPDATE \"ToDo\" SET ordine_visualizzazione = ? WHERE id_todo = ?";
        try (Connection conn = ConnessioneDatabase.getInstance().getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, ordine2);
                ps.setInt(2, id1);
                ps.addBatch();
                ps.setInt(1, ordine1);
                ps.setInt(2, id2);
                ps.addBatch();

                ps.executeBatch();
                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

}


