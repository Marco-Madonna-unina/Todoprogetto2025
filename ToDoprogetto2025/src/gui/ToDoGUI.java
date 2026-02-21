package gui;

import controller.Controller;
import model.ToDo;
import java.sql.SQLException;
import javax.swing.*;
import java.awt.*;

/**
 * The type To do gui.
 */
public class ToDoGUI extends JDialog {
    private JPanel toDoPanel;
    private JLabel LinkLabel;
    private JLabel DescrizioneLabel;
    private JLabel CondividiLabel;
    private JTextField titoloField;
    private JTextField scadenzaField;
    private JTextField linkField;
    private JTextField condivisioneField;
    private JTextArea descrizioneArea;
    private JButton aggiornaButton;
    private JButton coloreButton;
    private JButton immagineButton;
    private JButton completatoButton;
    private JButton ChecklistButton;
    private JLabel titoloLabel;
    private JLabel scadenzaLabel;
    private JLabel immagineLabel;
    private JLabel completatoLabel;

    private Controller controller;
    private GuiListaTodos updatedGUI;

    /**
     * Instantiates a new To do gui.
     *
     * @param controller         the controller
     * @param bachecaSelezionata the bacheca selezionata
     * @param utenteID           the utente id
     * @param owner              the owner
     */
    public ToDoGUI(Controller controller, String bachecaSelezionata, int utenteID, Window owner) {
        super(owner, "Nuovo ToDo", ModalityType.APPLICATION_MODAL);
        this.controller = controller;

        ToDo nuovo = new ToDo("Nuovo Titolo", utenteID, bachecaSelezionata);
        this.controller.passaToDo(nuovo);

        setupIniziale();
        configuraListener(bachecaSelezionata);

        setLocationRelativeTo(owner);

    }

    /**
     * Instantiates a new To do gui.
     *
     * @param ToDoselezionato the to doselezionato
     * @param controller      the controller
     * @param owner           the owner
     */
    public ToDoGUI(ToDo ToDoselezionato, Controller controller, Window owner) {
        super(owner, "Modifica ToDo: " + (ToDoselezionato != null ? ToDoselezionato.getTitolo() : ""), ModalityType.APPLICATION_MODAL);

        if (owner instanceof GuiListaTodos) {
            this.updatedGUI = (GuiListaTodos) owner;
        }

        this.controller = controller;
        this.controller.passaToDo(ToDoselezionato);

        setupIniziale();

        if (ToDoselezionato != null) {
            titoloField.setText(ToDoselezionato.getTitolo());
            descrizioneArea.setText(ToDoselezionato.getDescrizione());
            linkField.setText(ToDoselezionato.getLink());
            if (ToDoselezionato.getCondivisione() != null) {
                condivisioneField.setText(String.join(", ", ToDoselezionato.getCondivisione()));
            }
            if (ToDoselezionato.getScadenza() != null) {
                scadenzaField.setText(ToDoselezionato.getScadenza().toString());
                scadenzaLabel.setText("Scadenza: " + ToDoselezionato.getScadenza().toString());
            }

            if (ToDoselezionato.getSfondo() != null) {
                toDoPanel.setBackground(ToDoselezionato.getSfondo());
            }

            if (ToDoselezionato.getImmagine() != null) {
                mostraImmagineDaByte(ToDoselezionato.getImmagine());
            }

            configuraListener(ToDoselezionato.getCategoria());
            if (!controller.isUtenteAutore()) {
                titoloField.setEditable(false);
                descrizioneArea.setEditable(false);
                linkField.setEditable(false);
                scadenzaField.setEditable(false);
                condivisioneField.setEditable(false);

                aggiornaButton.setEnabled(false);
                coloreButton.setEnabled(false);
                immagineButton.setEnabled(false);

                this.setTitle("Visualizzazione ToDo (Sola Lettura)");
            } }

        setLocationRelativeTo(owner);

    }
    private void setupIniziale() {
        setContentPane(toDoPanel);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(950, 600);
        setResizable(true);
        if (controller.GetToDo() != null) {
            titoloLabel.setText("Titolo attuale: " + controller.getTitle());
        }
        updateCompletionButton();

    }
    private void configuraListener(String categoria) {
        aggiornaButton.addActionListener(e -> {
            String scadenzaTesto = scadenzaField.getText().trim();
            if (scadenzaTesto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Devi inserire una scadenza!", "Errore", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                java.time.LocalDate dataInserita = java.time.LocalDate.parse(scadenzaTesto);
                java.time.LocalDate oggi = java.time.LocalDate.now();

                if (dataInserita.isBefore(oggi)) {
                    JOptionPane.showMessageDialog(this,
                            "Non puoi viaggiare nel tempo! Inserisci una data futura o di oggi.",
                            "Data Scaduta",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                controller.setTitle(titoloField.getText().trim());
                controller.setDescription(descrizioneArea.getText().trim());
                controller.setLink(linkField.getText().trim());
                controller.setDueDate(dataInserita);

                String testoCondivisione = condivisioneField.getText().trim();
                java.util.List<String> listaUtenti = java.util.Arrays.asList(testoCondivisione.split("\\s*,\\s*"));
                controller.setSharedUsers(listaUtenti);

                if (controller.salvaToDodb(categoria)) {
                    if (updatedGUI != null) updatedGUI.aggiornaTabella();
                    JOptionPane.showMessageDialog(this, "Salvato con successo!");
                    dispose();
                }
            } catch (java.time.format.DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Formato data errato! Usa AAAA-MM-GG", "Errore", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Errore imprevisto: " + ex.getMessage());
            }
        });
        ChecklistButton.addActionListener(e -> {
            try {
                ToDo currentTodo = controller.GetToDo();
                if (currentTodo == null || currentTodo.getIdToDo() == 0) {
                    JOptionPane.showMessageDialog(this, "Salva il ToDo prima di gestire la checklist!");
                    return;
                }
                ToDo updatedToDo = controller.getToDoById(currentTodo.getIdToDo());
                controller.passaToDo(updatedToDo);
                JDialog dialog = new JDialog(this, "Checklist", true);
                dialog.setContentPane(new ChecklistGUI(updatedToDo, this, controller).getPanel());
                dialog.pack();
                dialog.setLocationRelativeTo(this);
                dialog.setVisible(true);

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Errore nel caricamento della checklist.");
            }
        });

        completatoButton.addActionListener(e -> {
            controller.setCompleted(!controller.isCompleted());
            updateCompletionButton();
        });

        coloreButton.addActionListener(e -> {
            Color chosenColor = JColorChooser.showDialog(this, "Scegli colore", toDoPanel.getBackground());
            if (chosenColor != null) {
                controller.setBackgroundColor(chosenColor);
                toDoPanel.setBackground(chosenColor);
            }
        });

        immagineButton.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    byte[] bytes = java.nio.file.Files.readAllBytes(fc.getSelectedFile().toPath());
                    controller.setImagePath(bytes);
                    mostraImmagineDaByte(bytes);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }

    /**
     * Update completion button.
     */
    public void updateCompletionButton() {
        boolean completed = controller.isCompleted();
        completatoButton.setText(completed ? "Completato" : "Non completato");
        completatoLabel.setText("Stato: " + (completed ? "Completato" : "Non completato"));
    }

    private void mostraImmagineDaByte(byte[] data) {
        if (data != null && data.length > 0) {
            ImageIcon icon = new ImageIcon(data);
            Image img = icon.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);
            immagineLabel.setIcon(new ImageIcon(img));
        }
    }
}