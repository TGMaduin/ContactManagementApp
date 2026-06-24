package se.lexicon;

import java.util.List;

public class ContactManager {
    private ContactList list;

    public ContactManager(ContactList list) {
        this.list = list;
    }

    public Contact createContact(String name) {
        return list.addContact(name);
    }

    public Contact getContact(int id) {
        return list.findById(id);
    }

    public boolean deleteContact(int id) {
        return list.deleteById(id);
    }

    public List<Contact> getAllContacts() {
        return list.getAllContacts();
    }
}