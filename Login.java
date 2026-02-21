import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Login extends JFrame implements ActionListener {
    private JLabel userLabel, passLabel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, signUpButton, guestButton;
    private JPanel panel, buttonPanel;

    public Login() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        setSize(Main.WIDTH, Main.HEIGHT);
        getContentPane().setBackground(new Color(45, 44, 43));
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        panel = new JPanel();
        panel.setPreferredSize(new Dimension(500, 650));
        panel.setBackground(new Color(45, 44, 43));
        panel.setLayout(new GridBagLayout());

        GridBagConstraints constraints = new GridBagConstraints();

        constraints.gridx = 0;
        userLabel = new JLabel("Username");
        userLabel.setForeground(Color.white);
        panel.add(userLabel, constraints);

        constraints.gridx = 1;
        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(200, 30));
        panel.add(usernameField, constraints);

        constraints.gridy = 1;
        panel.add(Box.createVerticalStrut(25), constraints);

        constraints.gridx = 0;
        constraints.gridy = 2;
        passLabel = new JLabel("Password");
        passLabel.setForeground(Color.white);
        panel.add(passLabel, constraints);

        constraints.gridx = 1;
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(200, 30));
        panel.add(passwordField, constraints);

        constraints.gridy = 3;
        panel.add(Box.createVerticalStrut(15), constraints);

        constraints.gridy = 4;
        buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(45, 44, 43));
        buttonPanel.setLayout(new GridBagLayout());
        panel.add(buttonPanel, constraints);

        constraints.gridx = 0;
        constraints.gridy = 0;
        loginButton = new JButton("Login");
        loginButton.setBackground(Color.black);
        loginButton.setForeground(Color.white);
        loginButton.addActionListener(this);
        buttonPanel.add(loginButton, constraints);

        constraints.gridx = 1;
        buttonPanel.add(Box.createHorizontalStrut(15), constraints);

        constraints.gridx = 2;
        signUpButton = new JButton("Sign up");
        signUpButton.setBackground(Color.black);
        signUpButton.setForeground(Color.white);
        signUpButton.addActionListener(this);
        buttonPanel.add(signUpButton, constraints);

        constraints.gridy = 1;
        buttonPanel.add(Box.createVerticalStrut(15), constraints);

        constraints.gridx = 1;
        constraints.gridy = 5;
        guestButton = new JButton("Continue as guest");
        guestButton.setBackground(Color.black);
        guestButton.setForeground(Color.white);
        guestButton.addActionListener(this);
        panel.add(guestButton, constraints);


        add(panel);
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == loginButton) {
            if(usernameField.getText().isEmpty() || new String(passwordField.getPassword()).isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return; //Exit the method
            }
            //let admin login
            if(usernameField.getText().equals("admin") && new String(passwordField.getPassword()).equals("admin")) {
                int option = JOptionPane.showConfirmDialog(null, "Succefully login as admin. Do you wish to terminate program?"
                        , "Admin authorization", JOptionPane.YES_NO_OPTION);
                if(option == 0) {
                    int answer = JOptionPane.showConfirmDialog(null, "Are you sure you want to terminate the program?", "Terminate program", JOptionPane.YES_NO_OPTION);
                    if(answer == 0) {
                        System.exit(0);
                    }else {
                        return; //Exit the method
                    }
                }else {
                    return; //Exit the method
                }
            }
            try {
                Scanner scanner = new Scanner(new File("users.txt"));
                while (scanner.hasNextLine()) {
                    String[] loginInfo = scanner.nextLine().split(",");
                    if (loginInfo[0].equals(usernameField.getText()) && loginInfo[1].equals(new String(passwordField.getPassword()))) {
                        JOptionPane.showMessageDialog(null, "Logged in successfully!");
                        Main.status = true; //Set user status as logged in
                        Main.username = usernameField.getText(); //Set the username
                        //Close the login window and open the movie window
                        dispose();
                        new Movie().setVisible(true);

                        return; //Exit the method
                    }
                }
                JOptionPane.showMessageDialog(null, "Invalid username or password.");

            } catch (FileNotFoundException ex) {
                JOptionPane.showMessageDialog(null, "File not found", "Error", JOptionPane.ERROR_MESSAGE);

            }

        }else if(e.getSource() == signUpButton) {
            dispose();
            new SignUp().setVisible(true);

        }else if(e.getSource() == guestButton) {
            int answer = JOptionPane.showConfirmDialog(null, "Are you sure you want to continue as a guest?", "Continue as guest", JOptionPane.YES_NO_OPTION);
            if(answer == 0) {
                Main.status = false; //Set user status as guest
                //Close the login window and open the movie window
                dispose();
                new Movie().setVisible(true);
            }
        }

    }

}