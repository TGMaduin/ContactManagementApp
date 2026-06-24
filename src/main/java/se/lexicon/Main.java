package se.lexicon;

public class Main {
    static void main() {

        ContactList contactList = new ContactList();
        ContactManager contactManager = new ContactManager(contactList);
        ContactManagerApp app = new ContactManagerApp(contactManager);

        app.start();
    }
}
