package gui;

import controller.Controller;
import model.ToDo;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

/**
 * The type Gui bacheche.
 */
public class GuiBacheche {
    private JList<String> listaBacheche;
    private JButton bottoneTodo;
    private JPanel pannelloprincipale;
    private JButton logout;
    private JButton bottoneCreaTodo;
    private JButton ELIMINAButton;
    private JButton CREAButton;
    private JButton MODIFICAButton;
    private JTextArea textArea1;

    /**
     * The Frame bacheche.
     */
    public final JFrame frameBacheche;
    private final DefaultListModel<String> listModel;
    private final String[] TUTTE_LE_CATEGORIE = {"Universita", "Lavoro", "Tempo Libero"};

    /**
     * Instantiates a new Gui bacheche.
     *
     * @param frameUtente the frame utente
     * @param controller  the controller
     * @param username    the username
     */
    public GuiBacheche(JFrame frameUtente, Controller controller , String username) {
        frameBacheche = new JFrame("Bacheca di " + username);
        frameBacheche.setContentPane(pannelloprincipale);
        frameBacheche.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        listModel = new DefaultListModel<>();
        List<String> bachecheSalvate = controller.getBacheche(controller.GetutenteID());

        for (String b : bachecheSalvate) {
            listModel.addElement(b);
        }

        listaBacheche.setModel(listModel);
        listaBacheche.setSelectedIndex(0);

        if (listaBacheche.getSelectedValue() != null) {
            textArea1.setText(controller.getDescrizioneBachecaDB(listaBacheche.getSelectedValue(), controller.GetutenteID()));
        }

        frameBacheche.pack();
        frameBacheche.setSize(1100, 700);
        frameBacheche.setLocationRelativeTo(null);
        frameBacheche.setVisible(true);

        listaBacheche.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    textArea1.setText(controller.getDescrizioneBachecaDB(listaBacheche.getSelectedValue(), controller.GetutenteID()));
                }
            }
        });

        textArea1.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {/* Metodo implementato necessariamente per Keylistener*/}

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    controller.addDescrizioneBachecaDB(listaBacheche.getSelectedValue(), controller.GetutenteID(), textArea1.getText());
                    e.consume();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {/* Metodo implementato necessariamente per Keylistener*/}
        });

        logout.addActionListener(e -> {
            frameBacheche.dispose();
            frameUtente.setVisible(true);
        });

        bottoneTodo.addActionListener(e -> {
            String bachecaSelezionata = listaBacheche.getSelectedValue();
            if (bachecaSelezionata == null) {
                JOptionPane.showMessageDialog(frameBacheche, "Seleziona una bacheca!");
                return;
            }
            List<ToDo> risultati = controller.recuperaTodoPerBacheca(bachecaSelezionata, controller.GetutenteID());
            if (risultati.isEmpty()) {
                JOptionPane.showMessageDialog(frameBacheche, "Nessun ToDo in " + bachecaSelezionata);
            } else {
                GuiListaTodos guiLista = new GuiListaTodos(frameBacheche, controller, bachecaSelezionata);
                guiLista.setVisible(true);
            }
        });

        bottoneCreaTodo.addActionListener(e -> {
            String bachecaSelezionata = listaBacheche.getSelectedValue();
            if (bachecaSelezionata == null) {
                JOptionPane.showMessageDialog(frameBacheche, "Devi selezionare una bacheca prima di creare un Todo!");
                return;
            }

            ToDoGUI dialog = new ToDoGUI(controller, bachecaSelezionata, controller.GetutenteID(), frameBacheche);
            dialog.pack();
            dialog.setLocationRelativeTo(frameBacheche);
            dialog.setVisible(true);
        });

        ELIMINAButton.addActionListener(e -> {
            String selezionata = listaBacheche.getSelectedValue();
            if (selezionata == null) return;
            if (JOptionPane.showConfirmDialog(frameBacheche, "Eliminare " + selezionata + "?", "Conferma", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                boolean successo = controller.eliminaBacheca(selezionata, controller.GetutenteID());
                if (successo) {
                    listModel.removeElement(selezionata);
                    textArea1.setText(null);
                } else {
                    JOptionPane.showMessageDialog(frameBacheche, "Errore nell'eliminazione della bacheca.");
                }
            }
        });

        CREAButton.addActionListener(e -> {
            List<String> disponibili = new ArrayList<>();
            for (String cat : TUTTE_LE_CATEGORIE) {
                if (!listModel.contains(cat)) {
                    disponibili.add(cat);
                }
            }
            if (disponibili.isEmpty()) {
                JOptionPane.showMessageDialog(frameBacheche, "Hai già tutte le bacheche!");
                return;
            }
            String scelta = (String) JOptionPane.showInputDialog(frameBacheche, "Scegli:", "Nuova", JOptionPane.QUESTION_MESSAGE, null, disponibili.toArray(), disponibili.getFirst());
            if (scelta != null) {
                if (controller.aggiungiBachecaDB(scelta, controller.GetutenteID())) {
                    listModel.addElement(scelta);
                    if(listaBacheche.getSelectedValue() == null) {
                        textArea1.setText("Descrizione, ENTER per salvare");
                    }
                } else {
                    JOptionPane.showMessageDialog(frameBacheche, "Errore nel salvataggio della bacheca.");
                }
            }
        });

        MODIFICAButton.addActionListener(e -> {
            int index = listaBacheche.getSelectedIndex();
            String vecchiaBacheca = listaBacheche.getSelectedValue();
            if (vecchiaBacheca == null) {
                JOptionPane.showMessageDialog(frameBacheche, "Seleziona una bacheca da modificare.");
                return;
            }
            List<String> disponibili = new ArrayList<>();
            for (String cat : TUTTE_LE_CATEGORIE) {
                if (!listModel.contains(cat)) {
                    disponibili.add(cat);
                }
            }
            if (disponibili.isEmpty()) {
                JOptionPane.showMessageDialog(frameBacheche, "Non ci sono altri tipi di bacheche disponibili!");
                return;
            }
            String nuovaBacheca = (String) JOptionPane.showInputDialog(frameBacheche, "Cambia '" + vecchiaBacheca + "' in:", "Modifica Bacheca", JOptionPane.QUESTION_MESSAGE, null, disponibili.toArray(), disponibili.getFirst());
            if (nuovaBacheca != null) {
                if (controller.modificaBacheca(vecchiaBacheca, nuovaBacheca, controller.GetutenteID())) {
                    listModel.set(index, nuovaBacheca);
                    JOptionPane.showMessageDialog(frameBacheche, "Bacheca modificata!");
                } else {
                    JOptionPane.showMessageDialog(frameBacheche, "Errore durante la modifica.");
                }
            }
        });
    }
}