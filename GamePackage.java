// Declare package named 'game'
package game;

// Import Scanner class to read user input from the console
import java.util.Scanner;

// Class representing indoor game players
class Indoor {
    // Array storing names of indoor players
    private String[] players;

    // Default constructor initializing default player names
    Indoor() {
        players = new String[]{"Player 1", "Player 2"};
    }

    // Parameterized constructor accepting a custom array of player names
    Indoor(String[] players) {
        this.players = players;
    }

    // Print all indoor game player names
    void display() {
        System.out.println("Indoor Game Players:");
        for (String player : players)
            System.out.println(player);
    }
}

// Class representing outdoor game players
class Outdoor {
    // Array storing names of outdoor players
    private String[] players;

    // Default constructor initializing default player names
    Outdoor() {
        players = new String[]{"Player 1", "Player 2"};
    }

    // Parameterized constructor accepting a custom array of player names
    Outdoor(String[] players) {
        this.players = players;
    }

    // Print all outdoor game player names
    void display() {
        System.out.println("Outdoor Game Players:");
        for (String player : players)
            System.out.println(player);
    }
}

// Main driver class to read indoor and outdoor player lists and display them
public class GamePackage {
    public static void main(String[] args) {
        // Create Scanner to read input from standard input
        Scanner sc = new Scanner(System.in);

        // Prompt for number of indoor game players
        System.out.print("Enter number of indoor game players: ");
        int n1 = sc.nextInt();
        // Consume leftover newline after nextInt()
        sc.nextLine();

        // Collect indoor player names into an array
        String[] indoorPlayers = new String[n1];
        for (int i = 0; i < n1; i++) {
            System.out.print("Enter indoor player " + (i + 1) + " name: ");
            indoorPlayers[i] = sc.nextLine();
        }

        // Prompt for number of outdoor game players
        System.out.print("Enter number of outdoor game players: ");
        int n2 = sc.nextInt();
        // Consume leftover newline after nextInt()
        sc.nextLine();

        // Collect outdoor player names into an array
        String[] outdoorPlayers = new String[n2];
        for (int i = 0; i < n2; i++) {
            System.out.print("Enter outdoor player " + (i + 1) + " name: ");
            outdoorPlayers[i] = sc.nextLine();
        }

        // Instantiate Indoor and Outdoor objects with user-provided player arrays
        Indoor indoor = new Indoor(indoorPlayers);
        Outdoor outdoor = new Outdoor(outdoorPlayers);

        // Display both player lists
        System.out.println();
        indoor.display();
        System.out.println();
        outdoor.display();

        // Close Scanner to release input stream resources
        sc.close();
    }
}
