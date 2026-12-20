package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
  public static void main(String [] args) {
      Service service = new Service();
      System.out.println("----  Welcome To Student Management System  ----");
      while (true) {
          System.out.println("Press the Following Operations : ");
          System.out.println("1.Add\n2.View\n3.Search\n4.Update\n5.Delete\n6.Exit");
          try {
              int inp = sc.nextInt();
              switch (inp) {
                  case 1:
                      System.out.print("Enter id: ");
                      int id = sc.nextInt();
                      sc.nextLine();
                      System.out.print("Enter name: ");
                      String name = sc.nextLine();
                      System.out.print("Enter marks: ");
                      float marks = sc.nextFloat();
                      service.add(id, name, marks);
                      break;
                  case 2:
                      service.view();
                      waits();
                      break;
                  case 3:
                      service.search(forid());
                      waits();
                      break;
                  case 4:
                      int uid = forid();
                      System.out.println("What do you want to change? 1 - Name, 2 - Marks");
                      int choice = sc.nextInt();
                      sc.nextLine();
                      if (choice == 1) {
                          System.out.print("Enter new name: ");
                          String newName = sc.nextLine();
                          service.updateName(uid, newName);
                      } else if (choice == 2) {
                          System.out.print("Enter new marks: ");
                          float newMarks = sc.nextFloat();
                          sc.nextLine();
                          service.updateMarks(uid, newMarks);
                      } else {
                          System.out.println("Invalid Input");
                      }
                      waits();
                      break;
                  case 5:
                      service.delete(forid());
                      waits();
                      break;
                  case 6:
                      System.out.println("----  Thanks  ----");
                      return;
                  default:
                      System.out.println("Invalid Input");
              }
          } catch (InputMismatchException e) {
              System.out.println("Please enter numbers only");
              sc.nextLine();
          }
      }
  }
  static public void waits(){
      System.out.println("Want to do More Operations Press Any Number");
      int press = sc.nextInt();
  }
  static public int forid(){
      System.out.print("Enter id: ");
      int id= sc.nextInt();
      return id;
  }
}
