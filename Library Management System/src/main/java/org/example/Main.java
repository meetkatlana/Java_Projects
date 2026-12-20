package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String [] args){
        Library_Service service = new Library_Service();
        System.out.println("----  Welcome To Library Management System  ----");
        while (true) {
            System.out.println("Press the Following Operations : ");
            System.out.println("1.Add Book\n2.Add Member\n3.View Book" +
                    "\n4.Issue Book\n5.Return Book\n6.Exit");
                int inp = sc.nextInt();
                switch (inp) {
                    case 1:
                        int id = getId();
                        System.out.print("Enter Book Title: ");
                        String name = sc.nextLine();
                        service.addBook(id, name);
                        waits();
                        break;
                    case 2:
                        System.out.print("Enter Member id: ");
                        int id_m = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Member Name: ");
                        String name_m = sc.nextLine();
                        service.addMember(id_m,name_m);
                        waits();
                        break;
                    case 3:
                        service.viewBooks();
                        waits();
                        break;
                    case 4:
                        System.out.println("Enter Member Id First:");
                        int m_id = sc.nextInt();
                        sc.nextLine();
                        int b_id = getId();;
                        service.issueBook(m_id , b_id);
                        waits();
                        break;
                    case 5:
                        service.returnBook(getId());
                        waits();
                        break;
                    case 6:
                        System.out.println("----  Thanks  ----");
                        return;
                    default:
                        System.out.println("Invalid Input");
                }
        }
    }
   static public void waits(){
        System.out.println("Want to do More Operations Press Any Number");
        int press = sc.nextInt();
    }
    static public int getId(){
        System.out.print("Enter Book id: ");
        int id = sc.nextInt();
        sc.nextLine();
        return id;
    }
}
