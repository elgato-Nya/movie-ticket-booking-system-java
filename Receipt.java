import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Receipt extends JFrame implements ActionListener {
    private JPanel topPanel, centerPanel, bottomPanel;
    private JButton backButton;
    private JTextArea movieArea, priceArea;
    private JScrollPane movieScroll, priceScroll; //just in case someone really purchase a lot of movie tickets to fit in textarea
    private JButton resetButton, printButton;
    private static Map<String, Map<String, Integer>> receiptMap = TicketSales.getReceipt(); // Get the receipt data from TicketSales class
    private final double TAX = 0.06; // 6% tax rate


    public Receipt(){
        setTitle("Receipt");
        setSize(Main.WIDTH, Main.HEIGHT);
        getContentPane().setBackground(new Color(58, 59, 67));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        //top panel
        topPanel = new JPanel();
        topPanel.setPreferredSize(new Dimension(Main.WIDTH, 100));
        topPanel.setBackground(new Color(45, 44, 43));
        topPanel.setLayout(new GridBagLayout());
        add(topPanel, BorderLayout.NORTH);

        GridBagConstraints topGBC = new GridBagConstraints();
        topGBC.anchor = GridBagConstraints.WEST;
        topGBC.weightx = 1.0;

        topGBC.insets = new Insets(5, 25, 5, 25);
        backButton = new JButton("Back");
        backButton.addActionListener(this);
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(Color.BLACK);
        backButton.setFocusable(false);
        topPanel.add(backButton, topGBC);

        topGBC.gridx = 1;
        topGBC.insets = new Insets(5, -100, 5, 0);
        JLabel receipt = new JLabel("Receipt", JLabel.CENTER);
        receipt.setFont(new Font("Arial", Font.BOLD, 50));
        receipt.setForeground(Color.WHITE);
        topPanel.add(receipt, topGBC);

        //center panel
        centerPanel = new JPanel();
        centerPanel.setBackground(new Color(58, 59, 67));
        centerPanel.setLayout(new GridBagLayout());
        add(centerPanel, BorderLayout.CENTER);

        GridBagConstraints receiptGBC = new GridBagConstraints();

        receiptGBC.insets = new Insets(5, -225, 5, 5);
        JLabel movieList = new JLabel("Movie List");
        movieList.setFont(new Font("Arial", Font.PLAIN, 30));
        movieList.setForeground(Color.WHITE);
        centerPanel.add(movieList, receiptGBC);

        receiptGBC.insets = new Insets(0,0,0,5);
        JLabel price = new JLabel("Price");
        price.setFont(new Font("Arial", Font.PLAIN, 30));
        price.setForeground(Color.WHITE);
        centerPanel.add(price, receiptGBC);

        receiptGBC.gridy = 1;
        movieArea = new JTextArea();
        movieArea.setFont(new Font("Arial", Font.PLAIN, 15));
        movieArea.setBackground(new Color(58, 59, 67));
        movieArea.setForeground(Color.WHITE);
        movieArea.setFocusable(false);
        movieArea.setWrapStyleWord(true);
        movieArea.setLineWrap(true);
        centerPanel.add(movieArea, receiptGBC);

        priceArea = new JTextArea();
        priceArea.setFont(new Font("Arial", Font.PLAIN, 15));
        priceArea.setBackground(new Color(58, 59, 67));
        priceArea.setForeground(Color.WHITE);
        priceArea.setFocusable(false);
        priceArea.setWrapStyleWord(true);
        priceArea.setLineWrap(true);
        centerPanel.add(priceArea, receiptGBC);


        int index = 1;
        //nested foreach loop to display the receipt data
        for (Map.Entry<String, Map<String, Integer>> movieEntry : receiptMap.entrySet()) {
            int j = 0;
            double totalSum = 0;
            String movieName = movieEntry.getKey();                                     //to get the movie name
            Map<String, Integer> ticketSales = movieEntry.getValue();                   //create variable to access with inner map

            movieArea.append(index + ". " + movieName + "\n   ");

            for (Map.Entry<String, Integer> ticketEntry : ticketSales.entrySet()) {     //loop to get the ticket type and tickets sold
                String ticketType = ticketEntry.getKey();
                Integer ticketsSold = ticketEntry.getValue();

                movieArea.append(ticketType + ": " + ticketsSold + "   ");

                //price calculation loop and display the price
                    for (int i = 0; i < Main.movieNames.length; i++) {
                        if (Main.movieNames[i].equalsIgnoreCase(movieName)) {
                            double sumPrice = Main.moviePrice[i*2 + j]*ticketsSold;
                            sumPrice *= Main.status ? 0.9 : 1; //ternary operator to set the price based on the status

                            totalSum += sumPrice;

                            break;
                        }
                    }
                    j++;


            }

            priceArea.append("Price: RM" + String.format("%.2f", totalSum) + "\n   ");
            movieArea.append("\n\n");
            priceArea.append("\n\n");
            index++;

        }

        movieScroll = new JScrollPane(movieArea);
        movieScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        movieScroll.setBorder(null);
        movieScroll.setPreferredSize(new Dimension(450, 450));
        centerPanel.add(movieScroll, receiptGBC);

        priceScroll = new JScrollPane(priceArea);
        priceScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        priceScroll.setBorder(null);
        priceScroll.setPreferredSize(new Dimension(150, 450));
        centerPanel.add(priceScroll, receiptGBC);

        bottomPanel = new JPanel();
        bottomPanel.setPreferredSize(new Dimension(Main.WIDTH, 100));
        bottomPanel.setBackground(new Color(45, 44, 43));
        bottomPanel.setLayout(new GridBagLayout());
        add(bottomPanel, BorderLayout.SOUTH);

        GridBagConstraints bottomGBC = new GridBagConstraints();
        bottomGBC.insets = new Insets(5, 50, 5, 50);
        resetButton = new JButton("Reset");
        resetButton.addActionListener(this);
        resetButton.setBackground(Color.WHITE);
        resetButton.setForeground(Color.BLACK);
        resetButton.setFocusable(false);
        bottomPanel.add(resetButton, bottomGBC);

        bottomGBC.gridx = 1;
        printButton = new JButton("Print");
        printButton.addActionListener(this);
        printButton.setBackground(Color.WHITE);
        printButton.setForeground(Color.BLACK);
        printButton.setFocusable(false);
        bottomPanel.add(printButton, bottomGBC);

    }

    //Method to generate receipt.txt and used in actionPerformed method for printButton
    private void getFileWriter() throws IOException {
        FileWriter writer = new FileWriter("receipt.txt");
        if (Main.status) {
            writer.write("Receipt (username: " + Main.username + ")\n\n");
        } else {
            writer.write("Receipt\n\n");
        }
        int index = 1;
        double totalPrice = 0;
        for (Map.Entry<String, Map<String, Integer>> movieEntry : receiptMap.entrySet()) {
            int j = 0;
            String movieName = movieEntry.getKey();
            Map<String, Integer> ticketSales = movieEntry.getValue();

            writer.write(index + ". " + movieName + "\n   ");
            for (Map.Entry<String, Integer> ticketEntry : ticketSales.entrySet()) {
                String ticketType = ticketEntry.getKey();
                Integer ticketsSold = ticketEntry.getValue();

                writer.write(ticketType + ": " + ticketsSold + "   ");
                for (int i = 0; i < Main.movieNames.length; i++) {
                    if (Main.movieNames[i].equalsIgnoreCase(movieName)) {
                        double sumPrice = Main.moviePrice[i*2 + j] * ticketsSold;
                        sumPrice *= Main.status ? 0.9 : 1; //ternary operator to set the price based on the status

                        if(j == 0) {
                            writer.write("\t\t\tPrice: RM" + String.format("%.2f", sumPrice) + "\n   ");
                        } else {
                            writer.write("\t\tPrice: RM" + String.format("%.2f", sumPrice) + "\n");
                        }
                        totalPrice += sumPrice;
                        break;
                    }
                }
                j++;
            }
            writer.write("\n");
            index++;
        }
        writer.write("\nTotal price: RM" + String.format("%.2f", totalPrice));
        writer.write("\nTax: RM" + String.format("%.2f", totalPrice * TAX));
        writer.write("\nGrand total: RM" + String.format("%.2f", totalPrice + totalPrice * TAX));
        writer.close();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == backButton){
            TicketPurchase.seatTotal = 0;
            if(Main.movieIndex < 4) {
                new Movie().setVisible(true);
            }else if(Main.movieIndex < 8) {
                new Movie1().setVisible(true);
            }
            dispose();
        }
        if(e.getSource() == resetButton){
            TicketSales.resetReceipt();
            MovieSeat.resetSeat();
            dispose();
            new Movie().setVisible(true);
        }
        if(e.getSource() == printButton){
            try {
                getFileWriter();

                if(Main.status) {
                    JOptionPane.showMessageDialog(null
                            , "Receipt generated successfully. \nThank you for choosing our service. Your account will be logged out."
                            , "Success", JOptionPane.INFORMATION_MESSAGE);
                    Main.status = false;
                }else {
                    JOptionPane.showMessageDialog(null
                            , "Receipt generated successfully. \nThank you for choosing our service."
                            , "Success", JOptionPane.INFORMATION_MESSAGE);
                }
                new Login().setVisible(true);
                dispose();

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Fail to generate receipt", "Error", JOptionPane.ERROR_MESSAGE);
            }
            TicketSales.resetReceipt(); //clear the receipt data after generating the receipt
            Main.customerCounter++; //increment the customer counter
        }

    }


}
