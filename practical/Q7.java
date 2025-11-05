class Q7 {
// class Notifier {

    // No parameters
    void alert() {
        System.out.println("🔔 General alert triggered.");
    }

    // One string parameter
    void alert(String message) {
        System.out.println("📢 Message alert: " + message);
    }

    // String and int parameters
    void alert(String message, int priority) {
        System.out.println("🚨 Priority " + priority + " alert: " + message);
    }

    // String and boolean parameters
    void alert(String message, boolean isUrgent) {
        String tag = isUrgent ? "⚠️ URGENT" : "ℹ️ Info";
        System.out.println(tag + ": " + message);
    }

    public static void main(String[] args) {
        Q7 n = new Q7();
        // Notifier n = new Notifier();

        n.alert();
        n.alert("System update available");
        n.alert("Battery low", 2);
        n.alert("Server down", true);
    }
}
