// Subclass Thread to define concurrent work in run()
class MyThread extends Thread {
    // Executed when the thread starts running
    public void run() {
        // Loop from 1 through 5 inclusive
        for(int i = 1;i<=5;i++){
            System.out.println("Thread running: " + i);
        }
    }
}

// Main driver class that creates and starts the custom thread
public class ThreadByExtending {
    public static void main(String[] args) {
        // Instantiate the custom thread
        MyThread t = new MyThread();
        // Start a new thread of execution, which calls run()
        t.start();
    }
}
