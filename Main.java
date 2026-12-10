import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.seedSampleData();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            System.out.println("=== Library Management System ===");

            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();

                try {
                    switch (choice) {
                        case "1":
                            listBooks(library);
                            break;
                        case "2":
                            searchBooks(library, scanner);
                            break;
                        case "3":
                            addBook(library, scanner);
                            break;
                        case "4":
                            registerMember(library, scanner);
                            break;
                        case "5":
                            borrowBook(library, scanner);
                            break;
                        case "6":
                            returnBook(library, scanner);
                            break;
                        case "7":
                            viewMemberRecords(library, scanner);
                            break;
                        case "0":
                            running = false;
                            System.out.println("Goodbye!");
                            break;
                        default:
                            System.out.println("Invalid option. Please choose 0-7.");
                    }
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. List all books");
        System.out.println("2. Search books");
        System.out.println("3. Add a new book");
        System.out.println("4. Register a member");
        System.out.println("5. Borrow a book");
        System.out.println("6. Return a book");
        System.out.println("7. View member borrow history");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private static void listBooks(Library library) {
        List<Book> books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        books.forEach(System.out::println);
    }

    private static void searchBooks(Library library, Scanner scanner) {
        System.out.print("Enter title, author, or ISBN: ");
        String query = scanner.nextLine();
        List<Book> matches = library.searchBooks(query);
        if (matches.isEmpty()) {
            System.out.println("No matching books found.");
            return;
        }
        matches.forEach(System.out::println);
    }

    private static void addBook(Library library, Scanner scanner) {
        System.out.print("Book ID (e.g. B004): ");
        String id = scanner.nextLine().trim();
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Author: ");
        String author = scanner.nextLine().trim();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Total copies: ");
        int copies = Integer.parseInt(scanner.nextLine().trim());

        library.addBook(new Book(id, title, author, isbn, copies));
        System.out.println("Book added successfully.");
    }

    private static void registerMember(Library library, Scanner scanner) {
        System.out.print("Member ID (e.g. M003): ");
        String id = scanner.nextLine().trim();
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        library.registerMember(new Member(id, name, email));
        System.out.println("Member registered successfully.");
    }

    private static void borrowBook(Library library, Scanner scanner) {
        System.out.print("Member ID: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Book ID: ");
        String bookId = scanner.nextLine().trim();

        BorrowRecord record = library.borrowBook(memberId, bookId);
        System.out.println("Checked out: " + record);
    }

    private static void returnBook(Library library, Scanner scanner) {
        System.out.print("Member ID: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Book ID: ");
        String bookId = scanner.nextLine().trim();

        BorrowRecord record = library.returnBook(memberId, bookId);
        System.out.println("Returned: " + (record != null ? record : "Completed"));
    }

    private static void viewMemberRecords(Library library, Scanner scanner) {
        System.out.print("Member ID: ");
        String memberId = scanner.nextLine().trim();
        List<BorrowRecord> records = library.getRecordsForMember(memberId);
        if (records.isEmpty()) {
            System.out.println("No borrow records found for " + memberId);
            return;
        }
        records.forEach(System.out::println);
    }
}
