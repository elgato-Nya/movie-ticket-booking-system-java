import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicketPurchase extends JFrame implements ActionListener {
    private String[] movieSypnosis = {
            "A group of superhumans created by a secret club are trained to be assassins and spies. " +
            "One of the superhumans escapes and seeks safety in a family home, endangering the covert programme. " +
            "When three robbers break into the residence, things go out of control."
            ,
            "Cinderella is a lovely and modest young lady who longs for happiness and love. " +
            "Sadly, she has no way of escaping the harshness of her nasty stepsisters and stepmother, who mistreat and torture her on a daily basis. " +
            "Her luck changes, though, when she comes upon an old book that is bound in flesh and has the power to call forth a fairy godmother. " +
            "Cinderella's wish is granted by the fairy godmother, and she decides to exact retribution."
            ,
            "Gru Jr., who is determined to harass his father, is welcomed into the family. " +
            "However, when criminal mastermind Maxime Le Mal breaks out of jail and swears retaliation against Gru, " +
            "their tranquil existence quickly comes tumbling down."
            ,
            "In order to care for his ailing grandmother, a young man quits his work. " +
            "What follows is a journey filled with complicated family dynamics, selflessness, and the search for happiness."
            ,
            "By all accounts, Joy, Sadness, Anger, Fear, and Disgust have been operating with great success. " +
            "But they are unsure of how to feel when anxiety appears."
            ,
            "Garfield is compelled to leave aside his extremely affluent life with Harald following a surprise encounter with his father, " +
            "the street cat Vic, whom he had long since lost. He schemes a wild heist with Vic and Odie."
            ,
            "An artist, 28, becomes lost in a vast, uninhabited woodland in western Ireland. " +
            "After taking cover, she unwittingly finds herself stuck with three strangers who are being followed every night by enigmatic beings."
            ,
            "A group of ghost hunters who routinely partake in paranormal activities are the focus of \"Zim Zim Ala Kazim.\" " +
            "When the crew comes across something odd during one of their missions, they realize that Ustaz Kazim is in danger. " +
            "At that point, the ghost hunters resolve to save Ustaz Kazim."
    };

    private JPanel topPanel, centerPanel, bottomPanel;
    private JButton backButton, nextButton;
    private JTextArea movieTextArea;
    private ImageIcon moviePoster;
    private JLabel movieLabel;
    private JPanel comboBoxPanel;
    private JComboBox<Integer> adultNum, childNum;
    private JButton addToCart, checkOut;
    public static int adultTickets, childTickets;
    public static int seatTotal = 0;


    public TicketPurchase() {
        setTitle("Ticket Purchase");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        setSize(Main.WIDTH, Main.HEIGHT);
        getContentPane().setBackground(new Color(58, 59, 67));
        setLayout(new BorderLayout());

        topPanel = new JPanel();
        topPanel.setPreferredSize(new Dimension(Main.WIDTH, 100));
        topPanel.setBackground(new Color(45, 44, 43));
        topPanel.setLayout(new GridBagLayout());
        setLocationRelativeTo(null);
        add(topPanel, BorderLayout.NORTH);

        GridBagConstraints topGBC = new GridBagConstraints();
        topGBC.insets = new Insets(5, 25, 5, 25);
        topGBC.anchor = GridBagConstraints.WEST;
        topGBC.weightx = 1.0;

        backButton = new JButton();
        backButton.setPreferredSize(new Dimension(60, 40));
        backButton.setIcon(Main.backIcon);
        backButton.setBorder(null);
        backButton.addActionListener(this);
        backButton.setBackground(new Color(45, 44, 43));
        backButton.setFocusable(false);
        topPanel.add(backButton, topGBC);

        topGBC.gridx = 1;
        topGBC.insets = new Insets(5, -100, 5, 0);
        JLabel title = new JLabel("Ticket Purchase", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        topPanel.add(title, topGBC);

        //Starts of centerPanel
        centerPanel = new JPanel();
        centerPanel.setBackground(new Color(58, 59, 67));
        centerPanel.setLayout(new GridBagLayout());
        add(centerPanel, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();

        moviePoster = new ImageIcon("poster/" + Main.moviePoster[Main.movieIndex]);
        Image originalImage = moviePoster.getImage();
        Image resizedImage = originalImage.getScaledInstance(150, 225, java.awt.Image.SCALE_SMOOTH);
        moviePoster = new ImageIcon(resizedImage);

        movieLabel = new JLabel(Main.movieNames[Main.movieIndex]);
        movieLabel.setHorizontalTextPosition(JLabel.CENTER);
        movieLabel.setVerticalTextPosition(JLabel.TOP);
        movieLabel.setForeground(Color.WHITE);
        movieLabel.setFont(new Font("Arial", Font.BOLD, 20));
        movieLabel.setIcon(moviePoster);
        movieLabel.setIconTextGap(10);
        centerPanel.add(movieLabel, gbc);

        gbc.gridy = 1;
        centerPanel.add(Box.createVerticalStrut(15), gbc);

        gbc.gridy = 2;
        movieTextArea = new JTextArea(movieSypnosis[Main.movieIndex]);
        movieTextArea.setPreferredSize(new Dimension(500, 100));
        movieTextArea.setBackground(new Color(58, 59, 67));
        movieTextArea.setForeground(Color.WHITE);

        //Make the text to continue to next line when it reaches the end of the text area (wrap text)
        movieTextArea.setLineWrap(true);
        movieTextArea.setWrapStyleWord(true);
        movieTextArea.setEditable(false);
        movieTextArea.setFocusable(false);
        centerPanel.add(movieTextArea, gbc);

        gbc.gridy = 3;
        centerPanel.add(Box.createVerticalStrut(15), gbc);

        //Starts of comboBox for number of tickets
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        comboBoxPanel = new JPanel();
        comboBoxPanel.setPreferredSize(new Dimension(500, 60));
        comboBoxPanel.setBackground(new Color(58, 59, 67));
        centerPanel.add(comboBoxPanel, gbc);
        
        GridBagConstraints comboBoxGBC = new GridBagConstraints(); //gbc for comboBox
        Integer[] number = {0, 1, 2, 3, 4, 5, 6, 7};

        comboBoxGBC.gridx = 0;
        JLabel adultLabel = new JLabel("Adult");
        adultLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        adultLabel.setForeground(Color.white);
        comboBoxPanel.add(adultLabel, comboBoxGBC);

        comboBoxGBC.gridx = 1;
        adultNum = new JComboBox<>(number);
        adultNum.addActionListener(this);
        adultNum.setPreferredSize(new Dimension(50, 20));
        adultNum.setBackground(Color.WHITE);
        adultNum.setForeground(Color.BLACK);
        adultNum.setFocusable(false);
        comboBoxPanel.add(adultNum, comboBoxGBC);

        comboBoxGBC.gridx = 2;
        JLabel childLabel = new JLabel("Child");
        childLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        childLabel.setForeground(Color.white);
        comboBoxPanel.add(childLabel, comboBoxGBC);

        comboBoxGBC.gridx = 3;
        childNum = new JComboBox<>(number);
        childNum.addActionListener(this);
        childNum.setPreferredSize(new Dimension(50, 20));
        childNum.setBackground(Color.WHITE);
        childNum.setForeground(Color.BLACK);
        childNum.setFocusable(false);
        comboBoxPanel.add(childNum, comboBoxGBC);

        comboBoxGBC.gridx = 4;
        comboBoxPanel.add(Box.createHorizontalStrut(15), comboBoxGBC);

        comboBoxGBC.gridx = 5;
        addToCart = new JButton("Add to Cart");
        addToCart.addActionListener(this);
        addToCart.setPreferredSize(new Dimension(100, 25));
        addToCart.setBackground(Color.white);
        addToCart.setForeground(Color.black);
        addToCart.setFocusable(false);
        addToCart.setBorder(null);
        comboBoxPanel.add(addToCart, comboBoxGBC);

        

// Starts of bottomPanel
        bottomPanel = new JPanel();
        bottomPanel.setPreferredSize(new Dimension(Main.WIDTH, 100));
        bottomPanel.setLayout(new GridBagLayout());
        bottomPanel.setBackground(new Color(45, 44, 43));
        add(bottomPanel, BorderLayout.SOUTH);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == backButton) {
            //reset the ticket count
            seatTotal = 0;
            adultTickets = 0;
            childTickets = 0;

            if(Main.movieIndex < 4) {
                dispose();
                new Movie().setVisible(true);
            }else if(Main.movieIndex < 8) {
                dispose();
                new Movie1().setVisible(true);
            }
        }

        if(e.getSource() == adultNum) {
            if(adultNum.getSelectedItem() != null) {
                adultTickets = (Integer) adultNum.getSelectedItem();
            }
        }
        if(e.getSource() == childNum) {
            if(childNum.getSelectedItem() != null){
                childTickets = (Integer) childNum.getSelectedItem();
            }
        }
        if(e.getSource() == addToCart) {
            if(!MovieSeat.run){
                if (adultTickets == 0 && childTickets == 0) {
                    JOptionPane.showMessageDialog(null
                            , "Please make sure either adult or child ticket has value"
                            , "Null ticket value", JOptionPane.WARNING_MESSAGE);
                    return;
                }

            }else {
                if(adultTickets == 0 && childTickets == 0) {
                    int choice = JOptionPane.showConfirmDialog(null
                            , "You have selected seats for this movie. If you clicked \"Yes\",system will proceed to generate receipt."
                            , "Do you want to continue?", JOptionPane.YES_NO_OPTION);
                    if (choice == 0) {
                        TicketSales.saveSaleToFile();
                        TicketSales.saveReceiptToFile();
                        new Receipt().setVisible(true);
                        dispose();
                        return;
                    }else {
                        return;
                    }
                }
            }
            seatTotal = adultTickets + childTickets;
            MovieSeat.counter++;
            MovieSeat.movieIndex[MovieSeat.counter] = Main.movieIndex;
            MovieSeat.seatCount = 0; //initialize seatCount value
            dispose();
            new MovieSeat().setVisible(true);

        }

    }
}
