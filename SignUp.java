import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class SignUp extends JFrame implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton signUpButton;

    public SignUp() {
        setTitle("Sign Up");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        getContentPane().setBackground(new Color(45, 44, 43));
        setSize(Main.WIDTH, Main.HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        JLabel userLabel = new JLabel("Username");
        userLabel.setForeground(Color.white);
        add(userLabel, gbc);

        gbc.gridx = 1;
        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(200, 30));
        add(usernameField, gbc);

        gbc.gridy = 1;
        gbc.gridx = 0;
        userLabel = new JLabel("Password");
        userLabel.setForeground(Color.white);
        add(userLabel, gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(200, 30));
        add(passwordField, gbc);

        gbc.gridy = 2;
        signUpButton = new JButton("Sign Up");
        signUpButton.addActionListener(this); // Add this as the action listener
        signUpButton.setBackground(Color.black);
        signUpButton.setForeground(Color.white);
        add(signUpButton, gbc);

        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == signUpButton) {
            if(usernameField.getText().isEmpty() || new String(passwordField.getPassword()).isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                FileWriter writer = new FileWriter("users.txt", true);
                writer.write(usernameField.getText() + "," + new String(passwordField.getPassword()) + "\n");
                writer.close();
                dispose();
                new Login().setVisible(true);
                JOptionPane.showMessageDialog(null, "Signed up successfully!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Please try again later", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

}