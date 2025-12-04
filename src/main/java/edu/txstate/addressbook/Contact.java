package edu.txstate.addressbook;

public class Contact {
    private String name;
    private String phone;
    private String email;
    private String address;

    public Contact(String name, String phone, String email, String address) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    
    @Override
    public String toString() {
        return name + " | " + phone + " | " + email;
    }

   
    public String toFileString() {
        
        return name + "|" + phone + "|" + email + "|" + address;
    }

    public static Contact fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 4) {
            
            return null;
        }
        return new Contact(parts[0], parts[1], parts[2], parts[3]);
    }
}
