import java.util.ArrayList;
import java.util.Scanner;

// Book class to store book details
class Book {
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void borrowBook() {
        isBorrowed = true;
    }

    public void returnBook() {
        isBorrowed = false;
    }

    @Override
    public String toString() {
        String status = (isBorrowed) ? "Borrowed" : "Available";
        return "Title: " + title + ", Author: " + author + ", Status: " + status;
    }
}

// Main Library Management System class
public class LibraryManagementSystem {
    private static ArrayList<Book> books = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Add a new book to the library
    public static void addBook() {
        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author Name: ");
        String author = scanner.nextLine();
        books.add(new Book(title, author));
        System.out.println("✅ Book added successfully!\n");
    }

    // Display all books
    public static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("⚠ No books available in the library.\n");
            return;
        }
        System.out.println("\n📚 List of Books:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
        System.out.println();
    }

    // Borrow a book
    public static void borrowBook() {
        displayBooks();
        if (books.isEmpty()) return;

        System.out.print("Enter book number to borrow: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice < 1 || choice > books.size()) {
            System.out.println("❌ Invalid choice.\n");
            return;
        }

        Book selectedBook = books.get(choice - 1);
        if (selectedBook.isBorrowed()) {
            System.out.println("⚠ This book is already borrowed.\n");
        } else {
            selectedBook.borrowBook();
            System.out.println("✅ You have borrowed \"" + selectedBook.getTitle() + "\".\n");
        }
    }

    // Return a book
    public static void returnBook() {
        displayBooks();
        if (books.isEmpty()) return;

        System.out.print("Enter book number to return: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice < 1 || choice > books.size()) {
            System.out.println("❌ Invalid choice.\n");
            return;
        }

        Book selectedBook = books.get(choice - 1);
        if (!selectedBook.isBorrowed()) {
            System.out.println("⚠ This book is not borrowed.\n");
        } else {
            selectedBook.returnBook();
            System.out.println("✅ You have returned \"" + selectedBook.getTitle() + "\".\n");
        }
    }

    // Main menu
    public static void main(String[] args) {
        int option;
        do {
            System.out.println("===== 📖 Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            option = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (option) {
                case 1:
                    addBook();
                    break;
                case 2:
                    displayBooks();
                    break;
                case 3:
                    borrowBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    System.out.println("👋 Exiting Library System. Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid option! Please try again.\n");
            }
        } while (option != 5);
    }
}
