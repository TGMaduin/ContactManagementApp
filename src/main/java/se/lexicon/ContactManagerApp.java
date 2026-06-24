package se.lexicon;

import java.util.List;

public class ContactManagerApp {

    private ContactManager contactManager;

    public ContactManagerApp(ContactManager contactManager){
        this.contactManager = contactManager;
    }

    public void start(){
        boolean running = true;

        while (running){
            printMainMenu();

            IO.print("Choose option: ");
            int choice = Integer.parseInt(IO.readln());

            switch (choice){
                case 1 -> createContact();
                case 2 -> listContacts();
                case 0 -> running = false;
                default -> IO.println("Invalid choice.");
            }
        }
    }

    public void printMainMenu(){

        IO.println("""
                
                ========================================
                |            Contact Manager           |
                ========================================
                1. Add contact
                2. List contacts
                
                0. Exit
                ========================================
                """);
    }

    private void createContact() {
        IO.print("Name: ");
        String name = IO.readln();
        Contact contact = contactManager.createContact(name);
        IO.print("Phone number: ");
        String phone = IO.readln();
        contact.addPhoneNumber(phone);
        IO.print("Email: ");
        String email = IO.readln();
        contact.addEmail(email);

        IO.println("Contact created.");
    }

    private void listContacts() {
        List<Contact> contacts = contactManager.getAllContacts();

        if (contacts.isEmpty()) {
            IO.println("No contacts found.");
            return;
        }

        IO.println("""
                
                ========================================
                |            Contact Manager           |
                ========================================""");

        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            IO.println(String.format("%d. %s", i + 1, contact.getName()));
        }

        IO.println("0. Back");

        IO.print("Open contact: ");
        int choice = Integer.parseInt(IO.readln());

        if (choice == 0) {
            return;
        }

        if (choice < 1 || choice > contacts.size()) {
            IO.println("Invalid choice.");
            return;
        }

        Contact selectedContact = contacts.get(choice - 1);
        showContactCard(selectedContact);
    }

    private void showContactCard(Contact contact) {
        boolean viewing = true;

        while (viewing) {
            printContactCard(contact);

            IO.println("""
                    
                    1. Edit name
                    2. Manage phone numbers
                    3. Manage emails
                    4. Delete contact
                    
                    0. Back
                    """);

            IO.print("Choose option: ");
            int choice = Integer.parseInt(IO.readln());

            switch (choice) {
                case 1 -> editName(contact);
                case 2 -> managePhoneNumbers(contact);
                case 3 -> manageEmails(contact);
                case 4 -> {
                    boolean deleted = deleteContact(contact);

                    if (deleted) {
                        viewing = false;
                    }
                }
                case 0 -> viewing = false;
                default -> IO.println("Invalid choice.");
            }
        }
    }

    private void printContactCard(Contact contact) {
        IO.println(String.format("""
                \n
                ========================================
                |            Contact Card              |
                ========================================
                %-7s: %s
                Phone numbers:""",
                "Name", contact.getName()));
        for (int i = 0; i < contact.getPhoneNumbers().size(); i++){
            IO.println(String.format("%d. %s", i + 1, contact.getPhoneNumbers().get(i)));
        }
        IO.println("Emails:");
        for (int i = 0; i < contact.getEmails().size(); i++){
            IO.println(String.format("%d. %s", i + 1, contact.getEmails().get(i)));
        }
    }

    private void editName(Contact contact) {

        IO.print("\nNew name: ");
        String newName = IO.readln();

        contact.setName(newName);

        IO.println("Contact updated.");
    }

    private void managePhoneNumbers(Contact contact){
        boolean managing = true;

        while (managing) {

            IO.println(String.format("""
                    
                    1. Add phone number
                    2. Edit phone number
                    3. Remove phone number
                    
                    0. Back
                    """));

            IO.print("Choose option: ");
            int choice = Integer.parseInt(IO.readln());

            switch (choice){
                case 1 -> addPhoneNumber(contact);
                case 2 -> editPhoneNumber(contact);
                case 3 -> removePhoneNumber(contact);
                case 0 -> managing = false;
                default -> IO.println("Invalid choice.");
            }

        }
    }

    private void manageEmails(Contact contact){
        boolean managing = true;

        while (managing) {

            IO.println(String.format("""
                    
                    1. Add email
                    2. Edit email
                    3. Remove email
                    
                    0. Back
                    """));

            IO.print("Choose option: ");
            int choice = Integer.parseInt(IO.readln());

            switch (choice){
                case 1 -> addEmail(contact);
                case 2 -> editEmail(contact);
                case 3 -> removeEmail(contact);
                case 0 -> managing = false;
                default -> IO.println("Invalid choice.");
            }

        }
    }

    private void addPhoneNumber(Contact contact){
        IO.print("\nNew phone number: ");
        String phoneNumber = IO.readln();
        contact.addPhoneNumber(phoneNumber);

        IO.println("\nContact updated.");
    }

    private void editPhoneNumber(Contact contact) {

        IO.println("\nPhone numbers:");
        for (int i = 0; i < contact.getPhoneNumbers().size(); i++){
            IO.println(String.format("%d. %s", i + 1, contact.getPhoneNumbers().get(i)));
        }

        IO.print("\nSelect phone number: ");
        int index = Integer.parseInt(IO.readln()) - 1;

        IO.print("\nNew phone number: ");
        String newPhoneNumber = IO.readln();

        contact.updatePhoneNumber(index, newPhoneNumber);

        IO.println("\nContact updated.");
    }

    private void removePhoneNumber(Contact contact) {

        IO.println("\nPhone numbers:");
        for (int i = 0; i < contact.getPhoneNumbers().size(); i++){
            IO.println(String.format("%d. %s", i + 1, contact.getPhoneNumbers().get(i)));
        }

        IO.print("\nSelect phone number: ");
        int index = Integer.parseInt(IO.readln()) - 1;
        contact.removePhoneNumber(index);

        IO.println("\nContact updated.");
    }

    private void addEmail(Contact contact){
        IO.print("\nNew email: ");
        String email = IO.readln();
        contact.addEmail(email);

        IO.println("\nContact updated.");
    }

    private void editEmail(Contact contact) {

        IO.println("\nEmails:");
        for (int i = 0; i < contact.getEmails().size(); i++){
            IO.println(String.format("%d. %s", i + 1, contact.getEmails().get(i)));
        }

        IO.print("\nSelect email: ");
        int index = Integer.parseInt(IO.readln()) - 1;

        IO.print("\nNew email: ");
        String newEmail = IO.readln();

        contact.updateEmail(index, newEmail);
        IO.println("\nContact updated.");
    }

    private void removeEmail(Contact contact) {

        IO.println("\nEmails:");
        for (int i = 0; i < contact.getEmails().size(); i++){
            IO.println(String.format("%d. %s", i + 1, contact.getEmails().get(i)));
        }

        IO.print("\nSelect email: ");
        int index = Integer.parseInt(IO.readln()) - 1;
        contact.removeEmail(index);

        IO.println("\nContact updated.");
    }

    private boolean deleteContact(Contact contact) {
        IO.print("\nDelete this contact? yes/no: ");
        String confirm = IO.readln();

        if (!confirm.equalsIgnoreCase("yes")) {
            IO.println("\nDelete cancelled.");
            return false;
        }

        if (contactManager.deleteContact(contact.getId())) {
            IO.println("\nContact deleted.");
        }
        else{
            IO.println("\nContact deletion failed.");
        }
        return true;
    }
}
