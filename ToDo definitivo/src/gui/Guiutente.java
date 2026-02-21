package gui;

import controller.Controller;
import javax.swing.*;


/**
 * The type Guiutente.
 */
public class Guiutente {
    private JButton Accedi;
    private JPanel panelLogin;
    private JLabel todotitolo;
    private JTextField campoutente;
    private JLabel utentetxt;
    private JLabel passwordtxt;
    private JPasswordField campopassword;
    private JButton btnRegistra;
    private static JFrame frameUtente;

    private Controller controller;


    /**
     * Main.
     *
     * @param args the args
     */
    public static void main (String[] args){
        frameUtente = new JFrame("Login");
        frameUtente.setContentPane(new Guiutente().panelLogin);
        frameUtente.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frameUtente.pack();
        frameUtente.setVisible(true);
        frameUtente.setSize(1100, 700);
        frameUtente.setLocationRelativeTo(null);


    }

    /**
     * Instantiates a new Guiutente.
     */
    public Guiutente(){

        controller = new Controller();
        Accedi.addActionListener(e -> {
            String userInserito = campoutente.getText();
            String passInserito = new String(campopassword.getPassword());
            boolean risultato = controller.autentica(userInserito, passInserito);

            if (risultato) {
                JOptionPane.showMessageDialog(panelLogin.getParent(), "Login effettuato con successo!", "Login effettuato", JOptionPane.INFORMATION_MESSAGE);
                campoutente.setText("");
                campopassword.setText("");
                frameUtente.setVisible(false);
                new GuiBacheche(frameUtente, controller, userInserito);


            } else {
                JOptionPane.showMessageDialog(panelLogin.getParent(), "Login fallito! Controlla i dati inseriti.", "Login fallito", JOptionPane.ERROR_MESSAGE);
            }
    });
        btnRegistra.addActionListener(e -> {
            String user = campoutente.getText();
            String pass = new String(campopassword.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(panelLogin, "Inserisci dati per registrarti!");
                return;
            }

            boolean registrato = controller.registraUtente(user, pass);
            if (registrato) {
                JOptionPane.showMessageDialog(panelLogin, "Registrazione effettuata! Ora puoi accedere.");
            } else {
                JOptionPane.showMessageDialog(panelLogin, "Errore: Utente già esistente?");
            }
        });

}
}

