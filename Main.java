
import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }
}

public class Main {
    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addBook();
                    break;
                case "2":
                    viewBooks();
                    break;
                case "3":
                    searchBook();
                    break;
                case "4":
                    removeBook();
                    break;
                case "5":
                    System.out.println("Thank you for using Library System!");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    static void addBook() {
        try {
            System.out.print("Enter Book ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Book b : books) {
                if (b.id == id) {
                    System.out.println("Book ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine().trim();

            System.out.print("Enter Author Name: ");
            String author = sc.nextLine().trim();

            if (title.isEmpty() || author.isEmpty()) {
                System.out.println("Fields cannot be empty!");
                return;
            }

            books.add(new Book(id, title, author));
            System.out.println("Book added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
        }
    }

    static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            System.out.println("ID: " + b.id
                + " | Title: " + b.title
                + " | Author: " + b.author);
        }
    }

    static void searchBook() {
        System.out.print("Enter book title to search: ");
        String title = sc.nextLine().trim();

        boolean found = false;

        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                System.out.println("Book Found!");
                System.out.println("ID: " + b.id);
                System.out.println("Title: " + b.title);
                System.out.println("Author: " + b.author);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    static void removeBook() {
        try {
            System.out.print("Enter Book ID to remove: ");
            int id = Integer.parseInt(sc.nextLine());

            boolean removed = books.removeIf(b -> b.id == id);

            if (removed) {
                System.out.println("Book removed successfully!");
            } else {
                System.out.println("Book ID not found!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Enter a valid Book ID!");
        }
    }
}
