package org.example;

import java.util.ArrayList;

public class Services {
      ArrayList<User_Data> ls = new ArrayList<>();

      private User_Data findById(int id){
          for(User_Data d : ls){
              if(d.getId() == id) {
                  return d;
              }
          }
          return null;
      }
      public void createAccount(int id , String name , String contact){
          if(findById(id) != null){
              System.out.println("Already Exits");
              return;
          }
          ls.add(new User_Data(id,name,contact));
          System.out.println("SuccessFull Created");
      }
      public void deposite(int id , float bal){
          User_Data u = findById(id);
          if(u == null){
              System.out.println("Account Not Found");
              return;
          }
          u.setBalance(u.getBalance()+ bal);
          System.out.println("SuccessFull Deposite");
      }
      public void withdraw(int id , float amt) throws InsufficientBalanceException{
          User_Data u = findById(id);
          if(u == null){
              System.out.println("Not Found");
              return;
          }
          if(u.getBalance() < amt){
                  throw new InsufficientBalanceException("Insufficient balance. Available "+u.getBalance());
          }
          u.setBalance(u.getBalance() - amt);
          System.out.println("Amount Successful WithDraw - New Balance "+u.getBalance());

      }
      public void balance_Check(int id){
          User_Data u = findById(id);
          if(u == null){
              System.out.println("Not Found");
              return;
          }
          System.out.println("User Balance : "+u.getBalance());
      }
      public void transfer(int id , float amt, int transferid) throws InsufficientBalanceException{
          User_Data u = findById(id);
          User_Data x = findById(transferid);
          if(u == null || x == null){
              System.out.println("Not Found");
              return;
          }
          if(u.getBalance() < amt){
              throw new InsufficientBalanceException("Insufficient balance. Available "+u.getBalance());
          }
          u.setBalance(u.getBalance() - amt);
          x.setBalance(x.getBalance() + amt);
          System.out.println("Sucessfull Amount Transfer to Id :"+transferid+"\nBalance : "+x.getBalance());
      }

    public static class InsufficientBalanceException extends Exception{
        public InsufficientBalanceException(String message){
            super(message);
        }
    }
}
