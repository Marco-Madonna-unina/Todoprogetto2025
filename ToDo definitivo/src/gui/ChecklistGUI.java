package gui;

import controller.Controller;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.sql.SQLException;
import model.*;

/**
 * The type Checklist gui.
 */
public class ChecklistGUI {


    private JPanel panel1;
    private JTextField Titolo;
    private JButton aggiungiAttività;
    private JTextArea textArea1;
    private JPanel panel2;
    private JPanel panel3;
    private JScrollPane JScrollPane;
    private JPanel panel4;
    private ToDoGUI Gui;

    /**
     * Instantiates a new Checklist gui.
     *
     * @param t          the t
     * @param GUItodo    the gu itodo
     * @param controller the controller
     * @throws SQLException the sql exception
     */
    public ChecklistGUI(ToDo t, ToDoGUI GUItodo, Controller controller) throws SQLException {
        this.Gui=GUItodo;
        controller.passaToDo(t);
        Titolo.setText("Checklist di " + controller.GetNome());
        textArea1.setEditable(false);
        Titolo.setEditable(false);

        aggiungiAttività.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = "";
                while (name.isEmpty() || controller.GetLista().contains(name)) {
                    name = JOptionPane.showInputDialog("Inserire il nome dell'Attività");
                    if (name == null)
                        return;
                }

                try {
                    controller.AddAttività(name);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
                controller.AggiornaToDo(t);
                Gui.updateCompletionButton();
                textArea1.append(controller.GetToDo().getChecklist().StampaChecklist() + "\n");
                setGUI(name, controller, t);
                    }
                });
        if (controller.GetToDo().getChecklist().getlist().isEmpty()) {
            controller.aggiornaGUI(controller.GetToDo().getIdToDo());
            controller.AggiornaToDo(t);
            if (!controller.GetLista().isEmpty())
                for (String print : controller.GetLista()) {
                    textArea1.append(print + "\n");
                    setGUI(print, controller, t);
                }
        }
        else{
            controller.GetLista().clear();
            textArea1.setText(null);
            for (Attività a :controller.GetToDo().getChecklist().getlist()){
                controller.GetLista().add(a.GetNome());
                setGUI(controller.GetLista().getLast(), controller, t);
                textArea1.append(a.GetNome() + "\n");
            }
        }
    }

    /**
     * Set gui.
     *
     * @param name       the name
     * @param controller the controller
     * @param t          the t
     */
    public void setGUI(String name, Controller controller, ToDo t){
            final JCheckBox newcheckbox =new JCheckBox();
            newcheckbox.setName(name);
            newcheckbox.setBackground(Color.BLACK);
            newcheckbox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    try {
                        controller.CompletaAttivita(newcheckbox.getName(), newcheckbox.isSelected());
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    controller.AggiornaToDo(t);
                    if(!controller.GetToDo().isCompletato() && controller.GetToDo().getChecklist().isChecklistComplete()){
                        controller.GetToDo().setCompletato(true);
                        Gui.updateCompletionButton();
                    }
                }
            });
            final JButton newrimuoviAttività =new JButton("-");
            newrimuoviAttività.setName(name);
            newrimuoviAttività.setBackground(Color.GRAY);
            newrimuoviAttività.setForeground(Color.BLACK);
            newrimuoviAttività.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        controller.RimuoviAttività(newrimuoviAttività.getName());
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    controller.AggiornaToDo(t);
                    textArea1.setText(null);
                    panel3.remove(newcheckbox);
                    panel3.revalidate();
                    panel4.remove(newrimuoviAttività);
                    panel4.revalidate();
                    for(String print : controller.GetLista()){
                        textArea1.append(print + "\n");
                    }
                    panel3.revalidate();
                    panel3.repaint();
                    panel4.revalidate();
                    panel4.repaint();
                }
            });
            panel3.add(newcheckbox);
            panel4.add(newrimuoviAttività);
            if(controller.GetToDo().getChecklist().getlist().get(controller.GetLista().indexOf(newcheckbox.getName())).GetStato())
                newcheckbox.setSelected(true);
        }

    /**
     * Get panel j panel.
     *
     * @return the j panel
     */
    public JPanel getPanel(){
        return panel1;
    }
    }

