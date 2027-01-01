import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Represents one contact and stores the contact's details.
class Contact {
    private String name;
    private String phoneNumber;
    private String email;

    // Creates a contact using the supplied details.
    public Contact(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // Getter methods return the contact details.
    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    // Setter methods update the contact details.
    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

// Manages the collection of contacts.
class ContactBook {
    private List<Contact> contacts;

    // Creates an empty contact list.
    public ContactBook() {
        this.contacts = new ArrayList<>();
    }

    // Adds a new contact to the contact list.
    public void addContact(String name, String phoneNumber, String email) {
        Contact contact = new Contact(name, phoneNumber, email);
        contacts.add(contact);
        System.out.println("Contact added successfully.");
    }

    // Displays all saved contacts.
    public void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Contact book is empty.");
        } else {
            System.out.println("Contact List:");

            for (int i = 0; i < contacts.size(); i++) {
                Contact contact = contacts.get(i);

                System.out.println((i + 1) + ". Name: " + contact.getName()
                        + ", Phone: " + contact.getPhoneNumber()
                        + ", Email: " + contact.getEmail());
            }
        }
    }

    // Updates an existing contact if the index is valid.
    public void editContact(int index, String name,
                            String phoneNumber, String email) {
        if (index >= 0 && index < contacts.size()) {
            Contact contact = contacts.get(index);

            contact.setName(name);
            contact.setPhoneNumber(phoneNumber);
            contact.setEmail(email);

            System.out.println("Contact updated successfully.");
        } else {
            System.out.println("Invalid contact index.");
        }
    }

    // Removes a contact if the index is valid.
    public void deleteContact(int index) {
        if (index >= 0 && index < contacts.size()) {
            Contact contact = contacts.remove(index);
            System.out.println("Contact deleted: " + contact.getName());
        } else {
            System.out.println("Invalid contact index.");
        }
    }
}

// Main class controls the Contact Book application.
public class ContactBookProgram {

    // Reads an integer safely without using Scanner.nextInt().
    private static int readInteger(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);

            // Read the entire input as a String.
            String input = scanner.nextLine();

            try {
                // Convert the String into an integer.
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException exception) {
                // Handle letters, blank input and invalid numbers.
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Starts and runs the Contact Book application.
    public static void main(String[] args) {
        ContactBook contactBook = new ContactBook();
        Scanner scanner = new Scanner(System.in);

        int choice;

        // Continue displaying the menu until the user selects 0.
        do {
            System.out.println("----- Contact Book -----");
            System.out.println("1. Add a contact");
            System.out.println("2. View contacts");
            System.out.println("3. Edit a contact");
            System.out.println("4. Delete a contact");
            System.out.println("0. Exit");

            choice = readInteger(scanner, "Enter your choice: ");
            System.out.println();

            switch (choice) {
                case 1:
                    // Collect details and add a new contact.
                    System.out.print("Enter the name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter the phone number: ");
                    String phoneNumber = scanner.nextLine();

                    System.out.print("Enter the email: ");
                    String email = scanner.nextLine();

                    contactBook.addContact(name, phoneNumber, email);
                    break;

                case 2:
                    // Display all contacts.
                    contactBook.viewContacts();
                    break;

                case 3:
                    // Read and validate the contact number to edit.
                    int editIndex = readInteger(
                            scanner, "Enter the index of the contact to edit: ");

                    System.out.print("Enter the new name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter the new phone number: ");
                    String newPhoneNumber = scanner.nextLine();

                    System.out.print("Enter the new email: ");
                    String newEmail = scanner.nextLine();

                    // Convert the displayed contact number to a list index.
                    contactBook.editContact(
                            editIndex - 1, newName, newPhoneNumber, newEmail);
                    break;

                case 4:
                    // Read the contact number and delete that contact.
                    int deleteIndex = readInteger(
                            scanner, "Enter the index of the contact to delete: ");

                    contactBook.deleteContact(deleteIndex - 1);
                    break;

                case 0:
                    // Exit the application.
                    System.out.println("Exiting Contact Book. Goodbye!");
                    break;

                default:
                    // Handle menu numbers that are not available.
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();

        } while (choice != 0);

        // Close the Scanner after the application finishes.
        scanner.close();
    }
}
