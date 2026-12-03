
class Book {
    int bookId;
    String title;
    String author;
    double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}

// Node for Singly Linked List (Tasks 1 & 2)
class BookNode {
    Book data;
    BookNode next;

    public BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}

// Node for Doubly Linked List (Task 3)
class HistoryNode {
    Book data;
    HistoryNode prev;
    HistoryNode next;

    public HistoryNode(Book data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

// ===================== TASK 1 & 2: SINGLY LINKED LIST + RECURSION =====================
class LibraryCatalog {

    // Task 1: remove duplicates from a list sorted by bookId, in-place, O(1) extra space
    public static BookNode removeDuplicates(BookNode head) {
        BookNode curr = head;
        while (curr != null && curr.next != null) {
            if (curr.data.bookId == curr.next.data.bookId) {
                curr.next = curr.next.next;   // bypass the duplicate node
            } else {
                curr = curr.next;             // move on only when no duplicate removed
            }
        }
        return head;
    }

    // Task 2: recursive, case-insensitive partial title search
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {                   // base case
            return 0;
        }
        int match = 0;
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            match = 1;
        }
        return match + searchByTitleRecursive(head.next, query);   // recursive case
    }

    // helper to print the catalog
    public static void display(BookNode head) {
        BookNode curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }
}

// ===================== TASK 3: DOUBLY LINKED LIST =====================
class ReadingHistory {
    private HistoryNode head, tail;

    // O(1) insert at end using tail pointer
    public void addHistory(Book book) {
        HistoryNode node = new HistoryNode(book);
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    // delete node by bookId; handles head, tail, middle and single-node cases
    public boolean removeHistory(int bookId) {
        HistoryNode curr = head;
        while (curr != null && curr.data.bookId != bookId) {
            curr = curr.next;
        }
        if (curr == null) return false;       // not found

        if (curr.prev != null) curr.prev.next = curr.next;
        else head = curr.next;                // deleting head

        if (curr.next != null) curr.next.prev = curr.prev;
        else tail = curr.prev;                // deleting tail

        return true;
    }

    public void displayForward() {
        System.out.print("History (Forward): ");
        HistoryNode curr = head;
        while (curr != null) {
            System.out.print(curr.data.toString().replaceAll(" \\(Rs\\. .*\\)$", ""));
            if (curr.next != null) System.out.print(" <-> ");
            curr = curr.next;
        }
        System.out.println();
    }

    public void displayBackward() {
        System.out.print("History (Backward): ");
        HistoryNode curr = tail;
        while (curr != null) {
            System.out.print(curr.data.toString().replaceAll(" \\(Rs\\. .*\\)$", ""));
            if (curr.prev != null) System.out.print(" <-> ");
            curr = curr.prev;
        }
        System.out.println();
    }
}

// ===================== TASK 4: STACK (LIFO) =====================
class ReturnStack {
    private static class Node {
        Book data;
        Node next;
        Node(Book data) { this.data = data; }
    }

    private Node top;

    // Push: O(1)
    public void returnBook(Book book) {
        Node node = new Node(book);
        node.next = top;
        top = node;
    }

    // Pop: O(1)
    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        Book b = top.data;
        top = top.next;
        return b;
    }

    // Peek: O(1)
    public Book peekTopReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        return top.data;
    }
}

// ===================== TASK 5: QUEUE (FIFO) =====================
class ReservationQueue {
    private static class Node {
        String name;
        Node next;
        Node(String name) { this.name = name; }
    }

    private Node front, rear;

    // Enqueue at rear: O(1)
    public void joinWaitlist(String studentName) {
        Node node = new Node(studentName);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
    }

    // Dequeue from front: O(1)
    public String allocateBook() {
        if (front == null) return null;
        String name = front.name;
        front = front.next;
        if (front == null) rear = null;       // queue became empty
        return name;
    }

    public void displayWaitlist() {
        System.out.print("Current Waitlist: ");
        Node curr = front;
        if (curr == null) System.out.print("(empty)");
        while (curr != null) {
            System.out.print(curr.name);
            if (curr.next != null) System.out.print(" -> ");
            curr = curr.next;
        }
        System.out.println();
    }
}

// ===================== MAIN (DRIVER) =====================
public class Main {
    public static void main(String[] args) {
        Book b1  = new Book(101, "Data Structures", "Mark", 400.0);
        Book b1d = new Book(101, "Data Structures", "Mark", 400.0);   // duplicate
        Book b2  = new Book(102, "Java Basics", "James", 300.0);
        Book b3  = new Book(103, "Python Guide", "Guido", 600.0);
        Book b4  = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b5  = new Book(105, "Computer Networks", "Andrew", 700.0);

        // build the sorted singly linked list
        BookNode head = new BookNode(b1);
        head.next = new BookNode(b1d);
        head.next.next = new BookNode(b2);
        head.next.next.next = new BookNode(b3);
        head.next.next.next.next = new BookNode(b4);
        head.next.next.next.next.next = new BookNode(b5);

        // Task 1
        System.out.println("1. After Task 1 (Remove Duplicates):");
        head = LibraryCatalog.removeDuplicates(head);
        System.out.print("Unique Catalog: ");
        LibraryCatalog.display(head);

        // Task 2
        System.out.println("\n2. After Task 2 (Recursive Search for \"data\"):");
        System.out.println("Recursive Search Results for 'data':");
        int total = LibraryCatalog.searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + total);

        // Task 3
        System.out.println("\n3. After Task 3 (Browsing History):");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b1);
        history.addHistory(b2);
        history.addHistory(b4);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();

        // Task 4
        System.out.println("\n4. After Task 4 (Return Drop-Box):");
        ReturnStack box = new ReturnStack();
        box.returnBook(b1);
        box.returnBook(b3);
        box.returnBook(b5);
        System.out.println("Top of Drop-Box: " + box.peekTopReturn());
        System.out.println("Processed Return: " + box.processReturn());
        System.out.println("Next Top of Drop-Box: " + box.peekTopReturn());

        // Task 5
        System.out.println("\n5. After Task 5 (Reservation Waitlist):");
        ReservationQueue q = new ReservationQueue();
        q.joinWaitlist("Aarav");
        q.joinWaitlist("Priya");
        q.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + q.allocateBook());
        q.displayWaitlist();
    }
}
