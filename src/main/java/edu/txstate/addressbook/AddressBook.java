package edu.txstate.addressbook;


import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AddressBook {
    private List<Contact> contacts;
    private String filePath;

    public AddressBook(String filePath) {
        this.filePath = filePath;
        this.contacts = new ArrayList<>();
        loadFromFile(); // populate on startup
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void addContact(Contact c) {
        contacts.add(c);
        saveToFile();
    }

    public void updateContact(int index, Contact c) {
        if (index >= 0 && index < contacts.size()) {
            contacts.set(index, c);
            saveToFile();
        }
    }

    public void deleteContact(int index) {
        if (index >= 0 && index < contacts.size()) {
            contacts.remove(index);
            saveToFile();
        }
    }

    public void loadFromFile() {
        contacts.clear();
        File file = new File(filePath);
        if (!file.exists()) {
            // No file yet; nothing to load
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Contact c = Contact.fromFileString(line);
                if (c != null) {
                    contacts.add(c);
                }
            }
        } catch (IOException e) {
            e.printStackTrace(); // optionally show a dialog in GUI later
        }
    }

    public void saveToFile() {
        File file = new File(filePath);
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            for (Contact c : contacts) {
                writer.println(c.toFileString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

