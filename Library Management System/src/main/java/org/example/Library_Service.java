package org.example;

import java.util.HashMap;

public class Library_Service {
    HashMap<Integer, Book_Data> books = new HashMap<>();
    HashMap<Integer, Member_Data> members = new HashMap<>();
    HashMap<Integer, Integer> issuedTo = new HashMap<>();

    public void addBook(int id , String name){
         if(books.containsKey(id)){
             System.out.println("Book Already Exists");
             return;
         }
         books.put(id,new Book_Data(id,name));
        System.out.println("Book Added !!");
    }
    public void addMember(int id , String name){
        if(members.containsKey(id)){
            System.out.println("Member Already Exists");
            return;
        }
        members.put(id,new Member_Data(id,name));
        System.out.println("Member Added !!");
    }
    public void viewBooks(){
        if(books.isEmpty()){
            System.out.println("No Book");
            return;
        }
        for(Book_Data b : books.values())
        System.out.println("Book Id : "+b.getBook_id()+" Book Title : "+b.getBook_title()
                           +" Book Status : "+b.getBook_status());
    }
    public void issueBook(int m_id, int b_id){
        if(!members.containsKey(m_id)){
            System.out.println("Member Not Found");
            return;
        }
        Book_Data b = books.get(b_id);
        if (b == null) {
            System.out.println("Book Not Found");
            return;
        }
        if(b.getBook_status() == BookStatus.ISSUED){
            System.out.println("Book Already Issued");
            return;
        }
        b.setBook_status(BookStatus.ISSUED);
        issuedTo.put(b_id,m_id);
        System.out.println("Book Issued Successfully");
    }
    public void returnBook(int id){
        Book_Data b = books.get(id);
        if(b == null){
            System.out.println("Book Not Found");
            return;
        }
        if(b.getBook_status()==BookStatus.AVAILABLE){
            System.out.println("This Book Not Issued Yet");
            return;
        }
        b.setBook_status(BookStatus.AVAILABLE);
        issuedTo.remove(id);
        System.out.println("Book Return SucessFully");
    }
}
