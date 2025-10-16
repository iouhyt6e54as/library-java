//libray project by using java programe
package cslibrary;
import java.util.Scanner;
public class Cslibrary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         int no_books;
        System.out.print("Enter the number of books: ");
         no_books=input.nextInt();
      while(no_books<=0) {
             System.out.print("Eter another number:");
                    no_books=input.nextInt();
                no_books++;
      }
         String[] titles = new String[no_books];
        String[] descriptions = new String[no_books];
        boolean[] issued = new boolean[no_books];
        int count = 0;
         while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add a Book");
            System.out.println("2. Search for a Book");
            System.out.println("3. Issue a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Delete a Book");
            System.out.println("6. Edit Book Details");
            System.out.println("7. View All Books");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();
            input.nextLine(); // Consume the newline
             switch (choice) {
                case 1: // Add a Book
                    if (count < no_books) {
                        System.out.print("Enter book title: ");
                        String title = input.nextLine();
                        System.out.print("Enter book description: ");
                        String description = input.nextLine();
                        if (title.isEmpty()) {
                            System.out.println("Error: Title cannot be empty.");
                        } else {
                            titles[count] = title;
                            descriptions[count] = description;
                            issued[count] = false; // Initially available
                            count++;
                            System.out.println("Book added successfully.");
                        }
                    } else {
                        System.out.println("Error: Library is full.");
                    }
                    break;
                case 2: // Search for a Book
                    System.out.print("Search by (1) Title or (2) ID: ");
                    int search = input.nextInt();
                    input.nextLine(); // Consume the newline
                    if (search == 1) { // Search by Title
                        System.out.print("Enter book title to search: ");
                        String searchTitle = input.nextLine();
                        boolean found = false;
                        for (int i = 0; i < count; i++) {
                            if (titles[i].equalsIgnoreCase(searchTitle)) {
                                System.out.println("Book Found: ID = " + (i + 1));
                                System.out.println("Title: " + titles[i]);
                                System.out.println("Description: " + descriptions[i]);
                                System.out.println("Status: " + (issued[i] ? "Issued" : "Available"));
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Book not found.");
                        }
                    } else if (search == 2) { // Search by ID
                        System.out.print("Enter book ID to search: ");
                        int id = input.nextInt();
                        if (id > 0 && id <= count) {
                            System.out.println("Book Found:");
                            System.out.println("Title: " + titles[id - 1]);
                            System.out.println("Description: " + descriptions[id - 1]);
                            System.out.println("Status: " + (issued[id - 1] ? "Issued" : "Available"));
                        } else {
                            System.out.println("Invalid book ID.");
                        }
                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;
                case 3: // Issue a Book
                    System.out.print("Enter book ID to issue: ");
                    int issueID = input.nextInt();
                    if (issueID > 0 && issueID <= count) {
                        if (!issued[issueID - 1]) {
                            issued[issueID - 1] = true;
                            System.out.println("Book issued successfully.");
                        } else {
                            System.out.println("Error: Book is already issued.");
                        }
                    } else {
                        System.out.println("Invalid book ID.");
                    }
                    break;
                case 4: // Return a Book
                    System.out.print("Enter book ID to return: ");
                    int returnID = input.nextInt();
                    if (returnID > 0 && returnID <= count) {
                        if (issued[returnID - 1]) {
                            issued[returnID - 1] = false;
                            System.out.println("Book returned successfully.");
                        } else {
                            System.out.println("Error: Book was not issued.");
                        }
                    } else {
                        System.out.println("Invalid book ID.");
                    }
                    break;
                case 5: // Delete a Book
                    System.out.print("Enter book ID to delete: ");
                    int deleteID = input.nextInt();
                    if (deleteID > 0 && deleteID <= count) {
                        for (int i = deleteID - 1; i < count - 1; i++) {
                            titles[i] = titles[i + 1];
                            descriptions[i] = descriptions[i + 1];
                            issued[i] = issued[i + 1];
                        }
                        count--;
                        System.out.println("Book deleted successfully.");
                    } else {
                        System.out.println("Invalid book ID.");
                    }
                    break;
                case 6: // Edit Book Details
                    System.out.print("Enter book ID to edit: ");
                    int editID = input.nextInt();
                    input.nextLine(); // Consume the newline
                    if (editID > 0 && editID <= count) {
                        System.out.println("What would you like to edit?");
                        System.out.println("1. Title");
                        System.out.println("2. Description");
                        int edit = input.nextInt();
                        input.nextLine(); // Consume the newline

                        if (edit== 1) { // Edit Title
                            System.out.print("Enter new title: ");
                            String newTitle = input.nextLine();
                            titles[editID - 1] = newTitle;
                            System.out.println("Book title updated successfully.");
                        } else if (edit == 2) { // Edit Description
                            System.out.print("Enter new description: ");
                            String newDescription = input.nextLine();
                            descriptions[editID - 1] = newDescription;
                            System.out.println("Book description updated successfully.");
                        } else {
                            System.out.println("Invalid choice.");
                        }
                    } else {
                        System.out.println("Invalid book ID.");
                    }
                    break;
                case 7: // View All Books
                    System.out.println("Library Books:");
                    for (int i = 0; i < count; i++) {
                        System.out.println("ID: " + (i + 1));
                        System.out.println("Title: " + titles[i]);
                        System.out.println("Description: " + descriptions[i]);
                        System.out.println("Status: " + (issued[i] ? "Issued" : "Available"));
                        System.out.println("************************************************");
                    }
                    break;
                case 8: // Exit
                    System.out.println("Exiting Library Management System. Goodbye!");
                    input.close();
                    System.exit(0);
                    break;
                default:
                   System.out.println("Invalid choice. Please try again.");
                   break;
            }
    
       }
    }
  }
