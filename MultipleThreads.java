// Import PrintStream class (unused in current implementation)
import java.io.PrintStream;

// Thread subclass that prints numbers from 1 to 5
class NumberThread extends Thread {
    // Entry point executed when this thread starts
    public void run() {
        // Loop from 1 through 5 inclusive
        for (int i = 1; i <= 5; i++)
            System.out.println("Number Thread: " + i);
    }
}

// Thread subclass that prints uppercase letters from 'A' to 'E'
class LetterThread extends Thread {
    // Entry point executed when this thread starts
    public void run() {
        // Loop through characters 'A' to 'E' inclusive
        for (char ch = 'A'; ch <= 'E'; ch++)
            System.out.println("Letter Thread: " + ch);
    }
}

// Thread subclass that prints a greeting message five times
class MessageThread extends Thread {
    // Entry point executed when this thread starts
    public void run() {
        // Repeat the message 5 times
        for (int i = 1; i <= 5; i++)
            System.out.println("Message Thread: Hello");
    }
}

// Main driver class that creates and starts three concurrent threads
public class MultipleThreads {
    public static void main(String[] args) {
        // Instantiate each thread subclass
        NumberThread t1 = new NumberThread();
        LetterThread t2 = new LetterThread();
        MessageThread t3 = new MessageThread();

        // Schedule all three threads to run concurrently (invoking run() on separate threads)
        t1.start();
        t2.start();
        t3.start();
    }
}
