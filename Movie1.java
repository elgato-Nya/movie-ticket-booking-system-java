import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Movie1 extends JFrame implements ActionListener {
    private JPanel centerPanel, topPanel, bottomPanel; //layout panel;
    private JButton backButton;
    private JLabel[] movieLabel = new JLabel[4]; //holds the movie poster in movie panel
    private JLabel[][] priceTypeLabel = new JLabel[4][2]; //literally print only "member" and "non-member" for every price panel
    private JLabel[] priceTagLabel = new JLabel[4]; //display price
    private JButton[] movieButton = new JButton[4]; //holds the movie name and go to ticket purchase when clicked
    private JPanel[] pricePanel = new JPanel[4];
    private JButton prevButton, forwardButton; //change page button
    private JTextField pageField; //page number field

    public Movie1() {
        setTitle("Movie");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        setSize(Main.WIDTH, Main.HEIGHT);
        getContentPane().setBackground(new Color(58, 59, 67));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        topPanel = new JPanel();
        topPanel.setBackground(new Color(45, 44, 43));
        topPanel.setLayout(new GridBagLayout());
        add(topPanel, BorderLayout.NORTH);
        topPanel.setPreferredSize(new Dimension(Main.WIDTH, 100));

        GridBagConstraints topGBC = new GridBagConstraints();

        topGBC.insets = new Insets(5, 25, 5, 25);
        topGBC.anchor = GridBagConstraints.WEST;
        topGBC.weightx = 1.0;

        if(Main.status) {
            backButton = new JButton("Log out");}
        else {
            backButton = new JButton("Home");
        }

        backButton.addActionListener(this);
        backButton.setBackground(Color.white);
        backButton.setForeground(Color.black);
        backButton.setFocusable(false);
        topPanel.add(backButton, topGBC);


        //Starts of centerPanel
        centerPanel = new JPanel();
        centerPanel.setBackground(new Color(58, 59, 67));
        centerPanel.setLayout(new GridBagLayout());
        add(centerPanel, BorderLayout.CENTER);

        for(int i=0; i<4; i++) {

            ImageIcon originalIcon = new ImageIcon("poster/" + Main.moviePoster[i+4]);
            Image originalImage = originalIcon.getImage();
            Image resizedImage = originalImage.getScaledInstance(75, 110, java.awt.Image.SCALE_SMOOTH);
            ImageIcon resizedIcon = new ImageIcon(resizedImage);

            GridBagConstraints gbc = new GridBagConstraints();

            //general constraints attributes for moviePanel
            gbc.gridy = i;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.weightx = 1.0;

            gbc.gridx = 0;
            gbc.insets = new Insets(7, 25, 7, 5);
            movieLabel[i] = new JLabel();
            movieLabel[i].setIcon(resizedIcon);
            centerPanel.add(movieLabel[i], gbc);

            gbc.gridx = 1;
            gbc.insets = new Insets(7, 5, 7, 5);
            movieButton[i] = new JButton(Main.movieNames[i+4]);
            movieButton[i].setBackground(new Color(58, 59, 67));
            movieButton[i].setForeground(Color.WHITE);
            movieButton[i].setFont(new Font("Arial", Font.PLAIN, 12));
            movieButton[i].addActionListener(this);
            movieButton[i].setFocusable(false);
            movieButton[i].setBorder(null);
            movieButton[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            centerPanel.add(movieButton[i], gbc);

            gbc.gridx = 2;
            gbc.anchor = GridBagConstraints.EAST;
            pricePanel[i] = new JPanel();
            pricePanel[i].setBackground(new Color(58, 59, 67));
            pricePanel[i].setPreferredSize(new Dimension(250, 110));
            pricePanel[i].setLayout(new GridBagLayout());
            centerPanel.add(pricePanel[i], gbc);

        }

        //movie panel nested loop (to add price tag to the panel)
        GridBagConstraints priceGBC = new GridBagConstraints();
        for(int i=0; i<4; i++){
            for(int j=0; j<2; j++){
                priceGBC.anchor = GridBagConstraints.WEST;
                priceGBC.weightx = 1;

                priceGBC.gridy = j*2;
                priceGBC.insets = new Insets(0, 20, 2, 0);
                priceTypeLabel[i][j] = new JLabel(Main.type[j]);
                priceTypeLabel[i][j].setFont(new Font("Arial", Font.BOLD, 10));
                priceTypeLabel[i][j].setForeground(Color.white);
                pricePanel[i].add(priceTypeLabel[i][j], priceGBC);

                priceGBC.gridy = j*2+1;
                priceGBC.insets = new Insets(0, 20, 7, 0);
                if(j == 0)
                    priceTagLabel[i] = new JLabel("Adult: RM" + String.format("%.2f", Main.moviePrice[i*2+8] * 0.9)
                                              + ", Child: RM" + String.format("%.2f", Main.moviePrice[i*2+1+8] * 0.9));
                else
                    priceTagLabel[i] = new JLabel("Adult: RM" + String.format("%.2f", Main.moviePrice[i*2+8])
                                              + ", Child: RM" + String.format("%.2f", Main.moviePrice[i*2+1+8]));

                priceTagLabel[i].setFont(new Font("Arial", Font.PLAIN, 10));
                priceTagLabel[i].setForeground(Color.white);
                pricePanel[i].add(priceTagLabel[i], priceGBC);
            }
        }
        //End of centerPanel

        //Starts of bottomPanel
        bottomPanel = new JPanel();
        bottomPanel.setPreferredSize(new Dimension(Main.WIDTH, 100));
        bottomPanel.setBackground(new Color(45, 44, 43));
        bottomPanel.setLayout(new GridBagLayout());
        add(bottomPanel, BorderLayout.SOUTH);

        GridBagConstraints bottomGBC = new GridBagConstraints();

        bottomGBC.gridx = 0;
        bottomGBC.insets = new Insets(5, 5, 5, 5);
        prevButton = new JButton("<");
        prevButton.addActionListener(this);
        prevButton.setBackground(Color.white);
        prevButton.setForeground(Color.black);
        prevButton.setFocusable(false);
        bottomPanel.add(prevButton, bottomGBC);

        bottomGBC.gridx = 1;
        bottomGBC.insets = new Insets(5, 10, 10, 5);
        pageField = new JTextField("2");
        pageField.setPreferredSize(new Dimension(40, 30));
        pageField.setBackground(new Color(45, 44, 43));
        pageField.setForeground(Color.white);
        pageField.setFont(new Font("Arial", Font.BOLD, 12));
        pageField.setHorizontalAlignment(JTextField.CENTER);
        pageField.setEditable(false);
        pageField.setFocusable(false);
        bottomPanel.add(pageField, bottomGBC);

        bottomGBC.gridx = 2;
        bottomGBC.insets = new Insets(5, 5, 5, 5);
        forwardButton = new JButton(">");
        forwardButton.setEnabled(false);
        forwardButton.setBackground(Color.white);
        forwardButton.setForeground(Color.black);
        forwardButton.setFocusable(false);
        bottomPanel.add(forwardButton, bottomGBC);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == backButton) {
            dispose();
            new Login().setVisible(true);
        }

        for(int i=0; i<4; i++) {
            if (e.getSource() == movieButton[i]) {
                Main.movieIndex = i+4;
                dispose();
                new TicketPurchase().setVisible(true);
                return;
            }
        }

        if(e.getSource() == prevButton){
            new Movie().setVisible(true);
            dispose();
        }
    }

}