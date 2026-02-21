import javax.swing.*;
import java.awt.*;

public class Main {
    public static final int WIDTH = 750;
    public static final int HEIGHT = 750;
    public static boolean status;
    public static int movieIndex=0;
    public static String username;


    //movie poster file name
    public static String[] moviePoster = {"buas.jpeg", "cinderella curse.jpg", "despicable me 4.jpeg"
            , "how to make millions before grandma dies.jpg"
            , "insideout2.jpeg", "the garfield.jpg", "the wathcers.jpg", "zim zim ala kazim.jpg"};

    //movie title
    public static String[] movieNames = {"Buas", "Cinderella's Curse", "Despicable Me 4"
            , "How to Make Millions Before Grandma Dies"
            , "Inside Out 2", "The Garfield", "The Watchers", "Zim Zim Ala Kazim"};

    //movie price
    public static double[] moviePrice = {20.00, 15.00, 25.00, 20.00, 25.00, 20.00, 25.00, 20.00
            , 25.00, 20.00, 25.00, 20.00, 25.00, 20.00, 20.00, 15.00};
    public static String[] type = {"Member", "Non-Member"}; //to be used at Movie and Movie1 class in 2D array
    public static int customerCounter = 1;

    public static ImageIcon createIcon(String path, int x, int y){
        ImageIcon originalIcon = new ImageIcon(path);
        Image originalImage = originalIcon.getImage();
        Image resizedImage = originalImage.getScaledInstance(x, y, Image.SCALE_SMOOTH);
        return new ImageIcon(resizedImage);
    }
    public static ImageIcon homeIcon = createIcon("icon/home.png", 50, 30);
    public static ImageIcon backIcon = createIcon("icon/back.png", 60, 40);

    public static void main(String[] args) {
        new Login().setVisible(true);
    }
}

