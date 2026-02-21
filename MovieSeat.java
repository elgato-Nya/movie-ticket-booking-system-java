import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Map;
import java.util.HashMap;

public class MovieSeat extends JFrame implements ActionListener {
    private JPanel centerPanel, topPanel, bottomPanel; //layout panel;
    private JButton backButton;
    private JPanel seatPanel;
    private JButton[][][] seatButton = new JButton[8][5][8];
    private JButton confirmButton, anotherMovie;
    private ImageIcon emptySeat = Main.createIcon("icon/chair_empty.png", 50, 40);
    private ImageIcon redSeat = Main.createIcon("icon/chair_red.png", 50, 40);

    //map that holds the movie name, seat number and the seat status
    private static Map<String, Map<String, Boolean>> seats = new HashMap<>();
    char[] rowChar = {'A', 'B', 'C', 'D', 'E'};
    public static int seatCount;
    public static int[] movieIndex = new int[100];
    public static int counter;
    public static boolean run = false;


    public MovieSeat() {
        setTitle("Movie Seat");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        setSize(Main.WIDTH, Main.HEIGHT);
        getContentPane().setBackground(new Color(58, 59, 67));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        topPanel = new JPanel();
        topPanel.setPreferredSize(new Dimension(Main.WIDTH, 100));
        topPanel.setBackground(new Color(45, 44, 43));
        topPanel.setLayout(new GridBagLayout());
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
        JLabel title = new JLabel("Movie Seats", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        topPanel.add(title, topGBC);
        topPanel.add(title, topGBC);

        //Starts of centerPanel
        centerPanel = new JPanel();
        centerPanel.setBackground(new Color(58, 59, 67));
        centerPanel.setLayout(new GridBagLayout());
        add(centerPanel, BorderLayout.CENTER);

        seatPanel = new JPanel();
        seatPanel.setBackground(new Color(58, 59, 67));
        seatPanel.setLayout(new GridBagLayout());
        centerPanel.add(seatPanel);

        GridBagConstraints seatGBC = new GridBagConstraints();

        //initialize the seat buttons
        seatGBC.insets = new Insets(5, 5, 5, 5);
        for (int index = 0; index < 8; index++) {
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 8; j++) {
                    seatButton[index][i][j] = new JButton(String.valueOf(rowChar[i]) + (j + 1));
                    seatButton[index][i][j].setPreferredSize(new Dimension(50, 40));
                    seatButton[index][i][j].setIcon(redSeat);
                    seatButton[index][i][j].setVerticalTextPosition(SwingConstants.CENTER);
                    seatButton[index][i][j].setHorizontalTextPosition(SwingConstants.CENTER);
                    seatButton[index][i][j].setBorder(null);
                    seatButton[index][i][j].setBackground(new Color(58, 59, 67));
                    seatButton[index][i][j].setForeground(Color.white);
                    seatButton[index][i][j].setFocusable(false);
                    seatButton[index][i][j].addActionListener(this);
                }
            }
        }
        //add the seat buttons to the panel corresponding to the movie index
        for(int index=0; index<8; index++){
            if (index == movieIndex[counter]) {
                for(int i=0; i<5; i++){
                    for(int j=0; j<8; j++) {
                        seatGBC.gridy = i;
                        seatGBC.gridx = j;
                        seatPanel.add(seatButton[index][i][j], seatGBC);
                    }
                }
            }
        }
        //disable and mark button purchased
        for(Map.Entry<String, Map<String, Boolean>> movieEntry : seats.entrySet()) {
            String movieName = movieEntry.getKey();
            if(movieName.equalsIgnoreCase(Main.movieNames[movieIndex[counter]])) {
                for (Map.Entry<String, Boolean> seatEntry : movieEntry.getValue().entrySet()) {
                    if (seatEntry.getValue()) {
                        int row = seatEntry.getKey().charAt(0) - 'A';
                        int col = Integer.parseInt(seatEntry.getKey().substring(1)) - 1;
                        seatButton[movieIndex[counter]][row][col].setDisabledIcon(emptySeat);
                        seatButton[movieIndex[counter]][row][col].setEnabled(false);
                    }
                }
            }
        }
        //End of centerPanel

        //Starts of bottomPanel
        bottomPanel = new JPanel();
        bottomPanel.setPreferredSize(new Dimension(Main.WIDTH, 100));
        bottomPanel.setBackground(new Color(45, 44, 43));
        bottomPanel.setLayout(new FlowLayout());
        add(bottomPanel, BorderLayout.SOUTH);

        anotherMovie = new JButton("Select another movie");
        anotherMovie.addActionListener(this);
        anotherMovie.setBackground(Color.WHITE);
        anotherMovie.setFocusable(false);
        bottomPanel.add(anotherMovie);

        confirmButton = new JButton("Confirm");
        confirmButton.addActionListener(this);
        confirmButton.setBackground(Color.WHITE);
        confirmButton.setFocusable(false);
        bottomPanel.add(confirmButton);


    }
    //end of constructor

    //seat setter
    private void setSeat(String movieName, String seat) {
        Map<String, Boolean> movieSeats = seats.getOrDefault(movieName, new HashMap<>());
        movieSeats.put(seat, true);
        seats.put(movieName, movieSeats);
    }

    //set seat setter
    private int setSeatSetter() {
        if(seatCount < TicketPurchase.seatTotal){
            JOptionPane.showMessageDialog(null
                    , "Please select " + (TicketPurchase.seatTotal-seatCount) + " more seats"
                    , "Error", JOptionPane.ERROR_MESSAGE);
            run = false;
            return 1;
        }else if(seatCount > TicketPurchase.seatTotal){
            JOptionPane.showMessageDialog(null
                    , "You have selected " + (seatCount-TicketPurchase.seatTotal) + " more seats than needed"
                    , "Error", JOptionPane.ERROR_MESSAGE);
            run = false;
            return 1;
        }
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 8; j++) {
                if (seatButton[movieIndex[counter]][i][j].getIcon() == emptySeat) {
                    setSeat(Main.movieNames[movieIndex[counter]], String.valueOf(rowChar[i]) + (j+1));
                }
            }
        }
        return 0;
    }
    //only used in Receipt class to reset this class map
    public static void resetSeat(){
        seats.clear();
    }

    //used in confirmButton and anotherMovie to add sale and receipt
    private void addSaleAndReceipt() {
        TicketSales.addSale(Main.movieNames[Main.movieIndex], "Adult", TicketPurchase.adultTickets);
        TicketSales.addSale(Main.movieNames[Main.movieIndex], "Children", TicketPurchase.childTickets);
        TicketSales.addReceipt(Main.movieNames[Main.movieIndex], "Adult", TicketPurchase.adultTickets);
        TicketSales.addReceipt(Main.movieNames[Main.movieIndex], "Children", TicketPurchase.childTickets);

        TicketPurchase.adultTickets = 0;
        TicketPurchase.childTickets = 0;
    }


    public static void main(String[] args) {
        new MovieSeat().setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            TicketPurchase.seatTotal = 0;
            TicketPurchase.adultTickets = 0; //reset the ticket count
            TicketPurchase.childTickets = 0; //reset the ticket count
            dispose();
            if(Main.movieIndex < 4){
                new Movie().setVisible(true);
            } else {
                new Movie1().setVisible(true);
            }
        }

        //used to select seat and unselect seat for current user
        for(int index = 0; index < 8; index++) {
            if (index == movieIndex[counter]) {
                for (int i = 0; i < 5; i++) {
                    for (int j = 0; j < 8; j++) {
                        if (e.getSource() == seatButton[index][i][j]) {
                            if (seatButton[index][i][j].getIcon() == redSeat) {
                                seatButton[index][i][j].setIcon(emptySeat);
                                seatCount++;
                            } else {
                                seatButton[index][i][j].setIcon(redSeat);
                                seatCount--;
                            }
                        }
                    }
                }
            }
        }

        if(e.getSource() == anotherMovie) {
            run = true;
            int returnValue = setSeatSetter();

            if(returnValue == 0){
                addSaleAndReceipt();
                if (Main.movieIndex < 4) {
                    new Movie().setVisible(true);
                } else {
                    new Movie1().setVisible(true);
                }
                dispose();
            }
        }

        if(e.getSource() == confirmButton){
            int returnValue = setSeatSetter();

            if(returnValue == 0){
                addSaleAndReceipt();
                TicketSales.saveSaleToFile();
                TicketSales.saveReceiptToFile();
                new Receipt().setVisible(true);

                run = false; //reset the run variable
                dispose();
            }
        }

    }



}
