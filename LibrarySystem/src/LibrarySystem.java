import java.util.Scanner;
public class LibrarySystem {

    // Shared Variables
    static Scanner input = new Scanner(System.in);
    static String[][] books = new String[100][3];
    static int bookCount = 5;

    public static void main(String[] args) {
        books[0][0] = "B001";
        books[0][1] = "Python Programming";
        books[0][2] = "Available";

        books[1][0] = "B002";
        books[1][1] = "Harry Potter";
        books[1][2] = "Borrowed";

        books[2][0] = "B003";
        books[2][1] = "A-LEVEL BIOLOGY";
        books[2][2] = "Available";

        books[3][0] = "B004";
        books[3][1] = "The Witch";
        books[3][2] = "Available";

        books[4][0] = "B005";
        books[4][1] = "TPAT1";
        books[4][2] = "Borrowed";

        int choice = -1;

        // Main Menu
        while (choice != 0) {

            System.out.println("\n========================================");
            System.out.println("       LIBRARY MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("       Welcome to our Library!\n");
            System.out.println("  1. Display All Books");
            System.out.println("  2. Search Book");
            System.out.println("  3. Borrow Book");
            System.out.println("  4. Return Book");
            System.out.println("  5. Add New Book");
            System.out.println("  6. Display Available Books");
            System.out.println("  7. Display Borrowed Books");
            System.out.println("  8. Library Summary");
            System.out.println("  0. Exit");
            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                displayBooks();

            } else if (choice == 2) {
                searchBook();

            } else if (choice == 3) {
                borrowBook();

            } else if (choice == 4) {
                returnBook();

            } else if (choice == 5) {
                addBook();

            } else if (choice == 6) {
                displayAvailableBooks();

            } else if (choice == 7) {
                displayBorrowedBooks();

            } else if (choice == 8) {
                displaySummary();

            } else if (choice == 0) {
                System.out.println("\n========================================");
                System.out.println("   THANK YOU FOR USING OUR LIBRARY!");
                System.out.println("========================================");
                System.out.println("Goodbye!");
                System.out.println("Program Terminated.");

            } else {
                System.out.println("\nInvalid choice. Please try again.");
            }
        }

    }

    // ธนภัทร ภัทรบรรพต 692110183
    public static void displayBooks() {
        System.out.println("\n============= ALL BOOKS ================\n");
        System.out.println("ID\tBOOK NAME\t\tSTATUS");
        System.out.println("----------------------------------------");
        for (int i = 0; i < bookCount; i++) {
            System.out.println(books[i][0] + "\t" + books[i][1] + "\t\t" + books[i][2]);
        }
        System.out.println("----------------------------------------");
        System.out.println("Total Books: " + bookCount);
    }

    // ธนภัทร ภัทรบรรพต 692110183
    public static void searchBook() {
        System.out.println("\n============= SEARCH BOOK ==============\n");
        System.out.print("Enter Book ID: ");
        String searchId = input.next();
        boolean found = false;

        for (int i = 0; i < bookCount; i++) {
            if (books[i][0].equalsIgnoreCase(searchId)) {
                System.out.println("\nBook Found!");
                System.out.println("Book ID   : " + books[i][0]);
                System.out.println("Book Name : " + books[i][1]);
                System.out.println("Status    : " + books[i][2]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nBook Not Found!");
            System.out.println("Please check your Book ID.");
        }
    }

    // ลลิตรวี พิบูลย์ชัย  692110194
    public static void borrowBook() {
        System.out.println("\n============= BORROW BOOK ==============\n");
        System.out.print("Enter Book ID: ");
        String searchId = input.next();
        System.out.println();

        boolean isFound = false;

        for (int i = 0; i < bookCount; i++) {
            if (books[i][0].equals(searchId)) {
                isFound = true;
                if (books[i][2].equals("Available")) {
                    books[i][2] = "Borrowed";
                    System.out.println("Borrowing Successful!");
                    System.out.println("Book ID   : " + books[i][0]);
                    System.out.println("Book Name : " + books[i][1]);
                    System.out.println("Status    : " + books[i][2]);
                } else {
                    System.out.println("Sorry! This book is already borrowed.");
                }
                break;
            }
        }

        if (!isFound) {
            System.out.println("Book Not Found!");
            System.out.println("Please check your Book ID.");
        }
    }

    // ลลิตรวี พิบูลย์ชัย  692110194
    public static void returnBook() {
        System.out.println("\n============= RETURN BOOK ==============\n");
        System.out.print("Enter Book ID: ");
        String searchId = input.next();
        System.out.println();

        boolean isFound = false;

        for (int i = 0; i < bookCount; i++) {
            if (books[i][0].equals(searchId)) {
                isFound = true;
                if (books[i][2].equals("Borrowed")) {
                    books[i][2] = "Available";
                    System.out.println("Return Successful!");
                    System.out.println("Book ID   : " + books[i][0]);
                    System.out.println("Book Name : " + books[i][1]);
                    System.out.println("Status    : " + books[i][2]);
                } else {
                    System.out.println("Sorry! This book was not borrowed.");
                }
                break;
            }
        }

        if (!isFound) {
            System.out.println("Book Not Found!");
            System.out.println("Please check your Book ID.");
        }
    }

    // จันทกานต์ เพิ่มบุญมา 69211017
    public static void addBook() {
        System.out.print("Enter New Book ID: ");
        String id = input.nextLine();
        System.out.print("Enter Book Name: ");
        String name = input.nextLine();
        System.out.println();

        if (bookCount >= books.length) {
            System.out.println("Library is full! Cannot add more books.");
        } else {
            boolean duplicate = false;
            for (int i = 0; i < bookCount; i++) {
                if (books[i][0].equals(id)) {
                    duplicate = true;
                }
            }

            if (duplicate) {
                System.out.println("Error! This Book ID already exists.");
            } else {
                books[bookCount][0] = id;
                books[bookCount][1] = name;
                books[bookCount][2] = "Available";
                bookCount++;

                System.out.println("Book added successfully!");
                System.out.println();

                System.out.println("  ===== ALL BOOKS =====");
                System.out.println("ID       Name                Status");
                System.out.println("----------------------------------------");
                for (int i = 0; i < bookCount; i++) {
                    System.out.print(books[i][0] + "     " + books[i][1]);
                    for (int s = books[i][1].length(); s < 20; s++) {
                        System.out.print(" ");
                    }
                    System.out.println(books[i][2]);
                }
            }
        }
        System.out.println();
        System.out.print("Press Enter to continue...");
        input.nextLine();
    }

    // จันทกานต์ เพิ่มบุญมา 69211017
    public static void displayAvailableBooks() {
        System.out.println("===== AVAILABLE BOOKS =====");
        System.out.println("ID       Name");
        System.out.println("-----------------------------");

        int availableCount = 0;

        for (int i = 0; i < bookCount; i++) {
            if (books[i][2].equals("Available")) {
                System.out.println(books[i][0] + "     " + books[i][1]);
                availableCount++;
            }
        }

        System.out.println();
        if (availableCount == 0) {
            System.out.println("No available books at the moment.");
        } else {
            System.out.println("Available Books: " + availableCount);
        }

        System.out.println();
        System.out.print("Press Enter to continue...");
        input.nextLine();
    }

    // หฤษฎ์ กวินสุทธกาน 692110201
    public static void displayBorrowedBooks() {

        int borrowedCount = 0;

        System.out.println("\n=========== BORROWED BOOKS =============");
        System.out.println();
        System.out.println("ID\tBOOK NAME");
        System.out.println("----------------------------------------");

        for (int i = 0; i < bookCount; i++) {

            if (books[i][2].equals("Borrowed")) {

                System.out.println(books[i][0] + "\t" + books[i][1]);

                borrowedCount++;
            }
        }

        System.out.println("----------------------------------------");

        if (borrowedCount == 0) {
            System.out.println("No borrowed books.");
        }

        System.out.println("Borrowed Books: " + borrowedCount);
    }

    // หฤษฎ์ กวินสุทธกาน 692110201
    public static void displaySummary() {

        int availableCount = 0;
        int borrowedCount = 0;

        for (int i = 0; i < bookCount; i++) {

            if (books[i][2].equals("Available")) {
                availableCount++;

            } else if (books[i][2].equals("Borrowed")) {
                borrowedCount++;
            }
        }

        System.out.println("\n============ LIBRARY SUMMARY ===========");
        System.out.println();
        System.out.println("Total Books       : " + bookCount);
        System.out.println("Available Books   : " + availableCount);
        System.out.println("Borrowed Books    : " + borrowedCount);
        System.out.println("========================================");
    }
}