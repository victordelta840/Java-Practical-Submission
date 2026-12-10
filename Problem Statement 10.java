Problem Statement 10:
10. Library Management System: Develop a library management application where users can add, delete, search, and update books. Use Vector or ArrayList and Hashmap from the collection framework to manage records. Accept required input/data from the user. (Use concept of collection framework).

Code:
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Author: " + author;
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<Integer, Book> bookMap = new HashMap<>();
        ArrayList<Book> bookList = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            if (choice == 1) {
                System.out.print("Enter Book ID: ");
                int id = scanner.nextInt();
                scanner.nextLine(); 
                
                if (bookMap.containsKey(id)) {
                    System.out.println("Error: Book with this ID already exists.");
                    continue;
                }
                
                System.out.print("Enter Book Title: ");
                String title = scanner.nextLine();
                System.out.print("Enter Book Author: ");
                String author = scanner.nextLine();

                Book newBook = new Book(id, title, author);
                bookMap.put(id, newBook);
                bookList.add(newBook);
                System.out.println("Book added successfully.");

            } else if (choice == 2) {
                System.out.print("Enter Book ID to delete: ");
                int id = scanner.nextInt();
                
                if (bookMap.containsKey(id)) {
                    Book removedBook = bookMap.remove(id);
                    bookList.remove(removedBook);
                    System.out.println("Book deleted successfully.");
                } else {
                    System.out.println("Error: Book not found.");
                }

            } else if (choice == 3) {
                System.out.print("Enter Book ID to search: ");
                int id = scanner.nextInt();
                
                if (bookMap.containsKey(id)) {
                    System.out.println("Book Found: " + bookMap.get(id));
                } else {
                    System.out.println("Error: Book not found.");
                }

            } else if (choice == 4) {
                System.out.print("Enter Book ID to update: ");
                int id = scanner.nextInt();
                scanner.nextLine(); 
                
                if (bookMap.containsKey(id)) {
                    System.out.print("Enter new Title: ");
                    String newTitle = scanner.nextLine();
                    System.out.print("Enter new Author: ");
                    String newAuthor = scanner.nextLine();
                    
                    Book bookToUpdate = bookMap.get(id);
                    bookToUpdate.title = newTitle;
                    bookToUpdate.author = newAuthor;
                    
                    System.out.println("Book updated successfully.");
                } else {
                    System.out.println("Error: Book not found.");
                }

            } else if (choice == 5) {
                if (bookList.isEmpty()) {
                    System.out.println("The library is currently empty.");
                } else {
                    System.out.println("Library Books:");
                    for (Book b : bookList) {
                        System.out.println(b);
                    }
                }

            } else if (choice == 6) {
                System.out.println("Exiting application.");
                break;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
}

