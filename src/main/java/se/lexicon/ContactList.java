package se.lexicon;

import java.util.ArrayList;
import java.util.List;

public class ContactList {
    private List<Contact> contacts = new ArrayList<>();
    private int nextId = 1;

    public Contact addContact(String name) {
        Contact contact = new Contact(nextId++, name);
        contacts.add(contact);
        return contact;
    }

    public List<Contact> getAllContacts() {
        return contacts;
    }

    public Contact findById(int id) {
        for (Contact contact : contacts) {
            if (contact.getId() == id) {
                return contact;
            }
        }
        return null;
    }

    public boolean deleteById(int id) {
        Contact contact = findById(id);

        if (contact == null) {
            return false;
        }

        contacts.remove(contact);
        return true;
    }
}