package se.lexicon;

import java.util.ArrayList;
import java.util.List;

public class Contact {

    private int id;
    private String name;
    private List<String> phoneNumbers;
    private List<String> emails;
    //private String Adress;

    public Contact(int id, String name){
        this.id = id;
        this.name = name;
        this.phoneNumbers = new ArrayList<>();
        this.emails = new ArrayList<>();
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public List<String> getPhoneNumbers(){
        return phoneNumbers;
    }

    public List<String> getEmails(){
        return emails;
    }

    public void setName(String name){
        this.name = name;
    }

    public void addPhoneNumber(String phoneNumber){
        phoneNumbers.add(phoneNumber);
    }

    public void addEmail(String email){
        emails.add(email);
    }

    public void removePhoneNumber(int index){
        phoneNumbers.remove(index);
    }

    public void removeEmail(int index){
        emails.remove(index);
    }

    public void updatePhoneNumber(int index, String phoneNumber){
        phoneNumbers.set(index, phoneNumber);
    }

    public void updateEmail(int index, String email){
        emails.set(index, email);
    }


}
