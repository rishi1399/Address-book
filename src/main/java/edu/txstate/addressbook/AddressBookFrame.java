package edu.txstate.addressbook;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddressBookFrame extends JFrame {

    private AddressBook addressBook;
    private DefaultListModel<Contact> contactListModel;
    private JList<Contact> contactJList;

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField addressField;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;

    public AddressBookFrame(AddressBook addressBook) {
        this.addressBook = addressBook;
        setTitle("CS3354 Address Book");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null);

        initComponents();
        refreshList();
    }

    private void initComponents() {
     
        setLayout(new BorderLayout());

        
        contactListModel = new DefaultListModel<>();
        contactJList = new JList<>(contactListModel);
        contactJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane listScrollPane = new JScrollPane(contactJList);
        add(listScrollPane, BorderLayout.CENTER);

       
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());
        add(rightPanel, BorderLayout.EAST);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(8, 1, 5, 5));

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Address:"));
        addressField = new JTextField();
        formPanel.add(addressField);

        rightPanel.add(formPanel, BorderLayout.CENTER);

        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3, 5, 5));

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        rightPanel.add(buttonPanel, BorderLayout.SOUTH);

        
        contactJList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Contact selected = contactJList.getSelectedValue();
                if (selected != null) {
                    nameField.setText(selected.getName());
                    phoneField.setText(selected.getPhone());
                    emailField.setText(selected.getEmail());
                    addressField.setText(selected.getAddress());
                }
            }
        });

     
        addButton.addActionListener(e -> onAdd());
        updateButton.addActionListener(e -> onUpdate());
        deleteButton.addActionListener(e -> onDelete());
    }

    private void refreshList() {
        contactListModel.clear();
        for (Contact c : addressBook.getContacts()) {
            contactListModel.addElement(c);
        }
    }

    private void onAdd() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Contact c = new Contact(name, phone, email, address);
        addressBook.addContact(c);
        refreshList();
        clearFields();
    }

    private void onUpdate() {
        int index = contactJList.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Select a contact to update.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Contact updated = new Contact(name, phone, email, address);
        addressBook.updateContact(index, updated);
        refreshList();
        contactJList.setSelectedIndex(index); 
    }

    private void onDelete() {
        int index = contactJList.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Select a contact to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this contact?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            addressBook.deleteContact(index);
            refreshList();
            clearFields();
        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");
    }
}

