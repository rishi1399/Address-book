package edu.txstate.addressbook;


import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        
        String path = "contacts.txt";

        AddressBook addressBook = new AddressBook(path);

        SwingUtilities.invokeLater(() -> {
            AddressBookFrame frame = new AddressBookFrame(addressBook);
            frame.setVisible(true);
        });
    }
}

