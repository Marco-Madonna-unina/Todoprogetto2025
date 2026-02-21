package gui;

import controller.Controller;
import model.ToDo;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * The type Gui lista todos.
 */
public class GuiListaTodos extends JDialog {
    private JButton btnSu;
    private JButton btnGiu;
    private JPanel panel1;
    private JTextField textField1;
    private JTable tabella;
    private DefaultTableModel tableModel;
    private Controller controller;
    private String bachecaCorrente;
    private JButton btnElimina;
    private JButton btnSposta;
    private JButton btnModifica;
    private boolean finestraGiaAperta = false;

    /**
     * Instantiates a new Gui lista todos.
     *
     * @param parent     the parent
     * @param controller the controller
     * @param bacheca    the bacheca
     */
    public GuiListaTodos(JFrame parent, Controller controller, String bacheca) {
        super(parent, "Gestione Todo - " + bacheca, true);
        this.controller = controller;
        this.bachecaCorrente = bacheca;
        textField1 = new JTextField();
        textField1.setToolTipText("Cerca per titolo o per scadenza e premi INVIO");

        textField1.addKeyListener(new KeyListener(){
            @Override
            public void keyTyped(KeyEvent e) {/* Metodo aggiunto necessariamente per Keylistener */}

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER){
                    String testoRicerca = textField1.getText();
                    List<ToDo> risultati = controller.getToDosByNameDB(bachecaCorrente, controller.GetutenteID(), testoRicerca);

                    tableModel.setRowCount(0);

                    if (risultati == null || risultati.isEmpty()) {
                        aggiornaTabella();
                        btnSu.setEnabled(true);
                        btnGiu.setEnabled(true);
                    } else {
                        btnSu.setEnabled(false);
                        btnGiu.setEnabled(false);
                        for (ToDo t : risultati) {
                            tableModel.addRow(new Object[]{
                                    t.getIdToDo(),
                                    t.getTitolo(),
                                    t.getDescrizione(),
                                    t.getScadenza(),
                                    t.isCompletato(),
                                    t.getOrdine()
                            });
                        }
                    }
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {/* Metodo aggiunto necessariamente per Keylistener*/}
        });

        setSize(700, 450);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        String[] colonne = {"ID", "Titolo", "Descrizione", "Scadenza", "Completato", "Ordine"};

        tableModel = new DefaultTableModel(colonne, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabella = new JTable(tableModel);

        nascondiColonna(0);
        nascondiColonna(3);
        nascondiColonna(4);
        nascondiColonna(5);

        tabella.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                int modelRow = table.convertRowIndexToModel(row);
                Object dataObj = table.getModel().getValueAt(modelRow, 3);
                Object completatoObj = table.getModel().getValueAt(modelRow, 4);

                if (dataObj instanceof LocalDate) {
                    LocalDate scadenza = (LocalDate) dataObj;
                    boolean isCompletato = (completatoObj instanceof Boolean) ? (Boolean) completatoObj : false;

                    if (!scadenza.isAfter(LocalDate.now()) && !isCompletato) {
                        c.setForeground(Color.RED);
                        c.setFont(c.getFont().deriveFont(Font.BOLD));
                    } else {
                        c.setForeground(isSelected ? table.getSelectionForeground() : Color.BLACK);
                        c.setFont(c.getFont().deriveFont(Font.PLAIN));
                    }
                }
                if (isSelected) c.setBackground(table.getSelectionBackground());
                else c.setBackground(table.getBackground());
                return c;
            }
        });

        add(new JScrollPane(tabella), BorderLayout.CENTER);
        this.add(textField1, BorderLayout.NORTH);
        JPanel panelBottoni = new JPanel();
        btnModifica = new JButton("Apri Selezionato");
        btnSposta = new JButton("Sposta in altra Bacheca");
        btnElimina = new JButton("Elimina Selezionato");

        panelBottoni.add(btnModifica);
        panelBottoni.add(btnSposta);
        panelBottoni.add(btnElimina);
        add(panelBottoni, BorderLayout.SOUTH);



        tabella.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                gestisciPermessiBottoni();
            }
        });

        btnSposta.addActionListener(e -> {
            int riga = tabella.getSelectedRow();
            if (riga == -1) return;
            int id = (int) tableModel.getValueAt(riga, 0);
            List<String> bachecheAttive = controller.getBacheche(controller.GetutenteID());
            bachecheAttive.remove(bachecaCorrente);
            if (bachecheAttive.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Non ci sono altre bacheche!");
                return;
            }
            String scelta = (String) JOptionPane.showInputDialog(this, "Sposta in:", "Sposta Todo",
                    JOptionPane.QUESTION_MESSAGE, null, bachecheAttive.toArray(), bachecheAttive.get(0));
            if (scelta != null && controller.spostaTodo(id, scelta)) {
                JOptionPane.showMessageDialog(this, "Spostato con successo!");
                aggiornaTabella();
            }
        });

        btnElimina.addActionListener(e -> {
            int riga = tabella.getSelectedRow();
            if (riga == -1) return;
            int id = (int) tableModel.getValueAt(riga, 0);
            int conferma = JOptionPane.showConfirmDialog(this, "Vuoi davvero eliminare?", "Conferma", JOptionPane.YES_NO_OPTION);
            if (conferma == JOptionPane.YES_OPTION) {
                if (controller.eliminaTodo(id)) {
                    aggiornaTabella();
                } else {
                    JOptionPane.showMessageDialog(this, "Errore durante l'eliminazione.");
                }
            }
        });

        btnSu = new JButton("↑");
        btnGiu = new JButton("↓");
        panelBottoni.add(btnSu);
        panelBottoni.add(btnGiu);

        btnSu.addActionListener(e -> {
            int riga = tabella.getSelectedRow();
            if (riga > 0) {
                int modelRow = tabella.convertRowIndexToModel(riga);
                int modelRowSopra = tabella.convertRowIndexToModel(riga - 1);

                int idCorrente = (int) tableModel.getValueAt(modelRow, 0);
                int ordineCorrente = (int) tableModel.getValueAt(modelRow, 5);

                int idSopra = (int) tableModel.getValueAt(modelRowSopra, 0);
                int ordineSopra = (int) tableModel.getValueAt(modelRowSopra, 5);

                if (controller.scambiaOrdineDB(idCorrente, ordineCorrente, idSopra, ordineSopra)) {
                    aggiornaTabella();
                    tabella.setRowSelectionInterval(riga - 1, riga - 1);

                }
            }
        });

        btnGiu.addActionListener(e -> {
            int rigaVista = tabella.getSelectedRow();

            if (rigaVista != -1 && rigaVista < tabella.getRowCount() - 1) {

                int modelRowCorrente = tabella.convertRowIndexToModel(rigaVista);
                int modelRowSotto = tabella.convertRowIndexToModel(rigaVista + 1);
                int idCorrente = (int) tableModel.getValueAt(modelRowCorrente, 0);
                int ordineCorrente = (int) tableModel.getValueAt(modelRowCorrente, 5);
                int idSotto = (int) tableModel.getValueAt(modelRowSotto, 0);
                int ordineSotto = (int) tableModel.getValueAt(modelRowSotto, 5);

                if (controller.scambiaOrdineDB(idCorrente, ordineCorrente, idSotto, ordineSotto)) {
                    aggiornaTabella();

                    tabella.setRowSelectionInterval(rigaVista + 1, rigaVista + 1);
                }
            }
        });

        btnModifica.addActionListener(e -> {
            if (finestraGiaAperta) {

                return;
            }

            int rigaVista = tabella.getSelectedRow();
            if (rigaVista == -1) {
                JOptionPane.showMessageDialog(this, "Seleziona prima un ToDo!");
                return;
            }

            try {
                int rigaModello = tabella.convertRowIndexToModel(rigaVista);
                Object idObj = tableModel.getValueAt(rigaModello, 0);

                if (idObj == null)
                    return;


                int id = (int) idObj;
                ToDo selezionato = controller.getToDoById(id);

                if (selezionato != null) {

                    finestraGiaAperta = true;

                    controller.passaToDo(selezionato);

                    ToDoGUI dialog = new ToDoGUI(selezionato, controller, this);


                    dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                        @Override
                        public void windowClosed(java.awt.event.WindowEvent e) {
                            finestraGiaAperta = false;
                            aggiornaTabella();
                        }
                    });

                    dialog.pack();
                    dialog.setLocationRelativeTo(this);


                    dialog.setVisible(true);

                }
            } catch (Exception ex) {

                finestraGiaAperta = false;
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Errore durante l'apertura: " + ex.getMessage());
            }
        });
        aggiornaTabella();
    }

    private void gestisciPermessiBottoni() {
        int riga = tabella.getSelectedRow();
        if (riga != -1) {
            int id = (int) tableModel.getValueAt(riga, 0);
            try {
                ToDo selezionato = controller.getToDoById(id);
                controller.passaToDo(selezionato);
                boolean isAutore = controller.isUtenteAutore();
                btnElimina.setEnabled(isAutore);
                btnSposta.setEnabled(isAutore);
                String msg = isAutore ? null : "Azione permessa solo all'autore";
                btnElimina.setToolTipText(msg);
                btnSposta.setToolTipText(msg);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    /**
     * Aggiorna tabella.
     */
    public void aggiornaTabella() {
        tableModel.setRowCount(0);
        List<ToDo> todos = controller.recuperaTodoPerBacheca(bachecaCorrente, controller.GetutenteID());

        for (ToDo t : todos) {
            tableModel.addRow(new Object[]{
                    t.getIdToDo(),
                    t.getTitolo(),
                    t.getDescrizione(),
                    t.getScadenza(),
                    t.isCompletato(),
                    t.getOrdine()
            });
        }
        btnElimina.setEnabled(false);
        btnSposta.setEnabled(false);
        btnSu.setEnabled(true);
        btnGiu.setEnabled(true);
    }

    private void nascondiColonna(int indice) {
        tabella.getColumnModel().getColumn(indice).setMinWidth(0);
        tabella.getColumnModel().getColumn(indice).setMaxWidth(0);
        tabella.getColumnModel().getColumn(indice).setWidth(0);
    }
}


