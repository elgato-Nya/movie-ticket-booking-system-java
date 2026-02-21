import javax.swing.*;
import java.io.*;
import java.util.*;

public class TicketSales {
    //Map<movieName, Map<Adult/Child , ticketsSold>> (translated version for map below)
    private static Map<String, Map<String, Integer>> sales = new HashMap<>();
    private static Map<String, Map<String, Integer>> receipt = new HashMap<>();

    //Accessor
    public static Map<String, Map<String, Integer>> getReceipt() {
        return receipt;
    }
    //Literally just to reset the receipt, used in Receipt class
    public static void resetReceipt() {
        receipt.clear();
    }

    //Mutator (used in TicketPurchase class in actionPerformed method)
    public static void addSale(String movieName, String ticketType, int ticketsSold) {
        Map<String, Integer> movieSales = sales.getOrDefault(movieName, new HashMap<>());
        movieSales.put(ticketType, movieSales.getOrDefault(ticketType, 0) + ticketsSold);
        sales.put(movieName, movieSales);
    }
    public static void addReceipt(String movieName, String ticketType, int ticketsSold) {
        Map<String, Integer> movieReceipt = receipt.getOrDefault(movieName, new HashMap<>());
        movieReceipt.put(ticketType, movieReceipt.getOrDefault(ticketType, 0) + ticketsSold);
        receipt.put(movieName, movieReceipt);
    }

    //Save the sales data to a file
    public static void saveSaleToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("sales.txt"))) {
            for (Map.Entry<String, Map<String, Integer>> movieEntry : sales.entrySet()) {
                writer.write(movieEntry.getKey() + "\n");
                for (Map.Entry<String, Integer> ticketEntry : movieEntry.getValue().entrySet()) {
                    writer.write(ticketEntry.getKey() + ": " + ticketEntry.getValue());
                    writer.newLine();
                }
                writer.newLine();
            }
            writer.write("\nTotal customers for today: " + Main.customerCounter);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null
                    , "An error occurred while saving the sales data"
                    , "Error"
                    , JOptionPane.ERROR_MESSAGE);
        }
    }
    public static void saveReceiptToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("receipt.txt"))) {
            for (Map.Entry<String, Map<String, Integer>> movieEntry : receipt.entrySet()) {
                for (Map.Entry<String, Integer> ticketEntry : movieEntry.getValue().entrySet()) {
                    writer.write(movieEntry.getKey() + " (" + ticketEntry.getKey() + "): " + ticketEntry.getValue());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null
                    , "An error occurred while saving the receipt data"
                    , "Error"
                    , JOptionPane.ERROR_MESSAGE);
        }
    }
}