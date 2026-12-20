package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String [] args) {
        Services service = new Services();
        System.out.println("----  Welcome To Bank Management System  ----");
        while (true) {
            System.out.println("Press the Following Operations : ");
            System.out.println("1.Create_Account\n2.Deposit_Amt\n3.Withdraw_Amt" +
                    "\n4.Transfer_Amt\n5.Balance_Check\n6.Exit");
            try {
                int inp = sc.nextInt();
                switch (inp) {
                    case 1:
                        System.out.print("Enter id: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Phone_No: ");
                        String num = sc.nextLine();
                        service.createAccount(id, name, num);
                        waits();
                        break;
                    case 2:
                        int x = getId();
                        System.out.print("Enter Amount to Deposite :\t");
                        float amt = sc.nextFloat();
                        service.deposite(x,amt);
                        waits();
                        break;
                    case 3:
                        int temp = getId();
                        System.out.println("Enter Amount to Withdraw");
                        float bal = sc.nextFloat();
                        try{
                            service.withdraw(temp,bal);
                        }catch (Services.InsufficientBalanceException e){
                            System.out.println(e.getMessage());
                        }
                        waits();
                        break;
                    case 4:
                        int t_id = getId();
                        System.out.println("Enter Amount to Transfer");
                        float t_amt = sc.nextFloat();
                        System.out.println("Enter Account Id to Transfer Amt");
                        int tr_id = sc.nextInt();
                        try {
                            service.transfer(t_id, t_amt, tr_id);
                        }catch(Services.InsufficientBalanceException e){
                            System.out.println(e.getMessage());
                        }
                        waits();
                        break;
                    case 5:
                        service.balance_Check(getId());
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
    static public int getId(){
        System.out.println("Enter Id");
        int id = sc.nextInt();
        return id;
    }
    static public void waits(){
        System.out.println("Want to do More Operations Press Any Number");
        int press = sc.nextInt();
    }
}

