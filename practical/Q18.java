import java.util.*;

public class Q18 {
// public class StudentManager {
    public static void main(String[] args) {
        // ===== HashMap: Store student ID → Name =====
        HashMap<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Aarav");
        studentMap.put(102, "Diya");
        studentMap.put(103, "Kabir");

        System.out.println("All Students (HashMap):");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }

        // Check if a student exists
        int searchId = 102;
        if (studentMap.containsKey(searchId)) {
            System.out.println("Student with ID " + searchId + ": " + studentMap.get(searchId));
        }

        // Remove a student
        studentMap.remove(103);
        System.out.println("After removal: " + studentMap);

        // ===== TreeMap: Sorted student records =====
        TreeMap<Integer, String> sortedStudents = new TreeMap<>(studentMap);
        System.out.println("\nSorted Students (TreeMap):");
        sortedStudents.forEach((id, name) -> System.out.println("ID: " + id + ", Name: " + name));

        // First and last entries
        System.out.println("First Entry: " + sortedStudents.firstEntry());
        System.out.println("Last Entry: " + sortedStudents.lastEntry());

        // ===== LinkedList: Recent student activities =====
        LinkedList<String> activityLog = new LinkedList<>();
        activityLog.add("Aarav submitted assignment");
        activityLog.add("Diya joined group project");
        activityLog.addFirst("Kabir logged in");
        activityLog.addLast("Aarav logged out");

        System.out.println("\nRecent Activities (LinkedList):");
        for (String activity : activityLog) {
            System.out.println(activity);
        }

        // Peek and poll operations
        System.out.println("Next activity: " + activityLog.peek());
        System.out.println("Processing activity: " + activityLog.poll());
        System.out.println("Remaining activities: " + activityLog);
    }
}





// import java.util.*;

// public class Q18 {
// // public class CollectionDemo {
//     public static void main(String[] args) {
//         // HashMap: store contacts (name → phone)
//         HashMap<String, String> contacts = new HashMap<>();
//         contacts.put("Aarav", "9876543210");
//         contacts.put("Diya", "9123456780");
//         System.out.println("Contacts (HashMap): " + contacts);

//         // TreeMap: sorted contacts
//         TreeMap<String, String> sortedContacts = new TreeMap<>(contacts);
//         System.out.println("Sorted Contacts (TreeMap): " + sortedContacts);

//         // LinkedList: recent messages
//         LinkedList<String> messages = new LinkedList<>();
//         messages.add("Hi Aarav!");
//         messages.add("Meeting at 5 PM");
//         messages.addFirst("Urgent: Call me!");
//         System.out.println("Recent Messages (LinkedList): " + messages);
//     }
// }
