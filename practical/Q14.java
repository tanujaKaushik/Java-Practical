class Printer extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++)
            System.out.println("Printing page " + i);
    }
}

class Downloader extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++)
            System.out.println("Downloading file " + i);
    }
}

// public class ThreadDemo {
public class Q14 {
    public static void main(String[] args) {
        Printer p = new Printer();
        Downloader d = new Downloader();

        p.start(); // starts Printer thread
        d.start(); // starts Downloader thread
    }
}
