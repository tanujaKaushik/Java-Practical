class MessageBox {
    String message;
    boolean hasMessage = false;

    synchronized void put(String msg) {
        while (hasMessage) {
            try { wait(); } catch (InterruptedException e) {}
        }
        message = msg;
        hasMessage = true;
        System.out.println("Produced: " + msg);
        notify();
    }

    synchronized String get() {
        while (!hasMessage) {
            try { wait(); } catch (InterruptedException e) {}
        }
        hasMessage = false;
        System.out.println("Consumed: " + message);
        notify();
        return message;
    }
}

class Producer extends Thread {
    MessageBox box;

    Producer(MessageBox box) {
        this.box = box;
    }

    public void run() {
        String[] msgs = {"Java", "Threads", "Sync", "Done"};
        for (String msg : msgs) box.put(msg);
    }
}

class Consumer extends Thread {
    MessageBox box;

    Consumer(MessageBox box) {
        this.box = box;
    }

    public void run() {
        for (int i = 0; i < 4; i++) box.get();
    }
}

public class Q15 {
// public class ProducerConsumerDemo {
    public static void main(String[] args) {
        MessageBox box = new MessageBox();
        new Producer(box).start();
        new Consumer(box).start();
    }
}
