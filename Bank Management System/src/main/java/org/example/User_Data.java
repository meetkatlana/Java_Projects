package org.example;

public class User_Data {
    private int id;
    private String name;
    private String contact;
    private float balance;

    public User_Data(int id , String name , String contact){
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.balance = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }
}
