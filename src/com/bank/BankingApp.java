package com.bank;

import java.util.Scanner;
/*public class BankingApp {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    AccountDAO dao = new AccountDAO();

    try {
        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();

        Account acc = dao.getAccount(id);

        if (acc == null) {
            System.out.println("Account not found");
            return;
        }

        System.out.println("Welcome " + acc.getName());
        System.out.println("Balance: " + acc.getBalance());

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }

    sc.close();
}
}*/


public class BankingApp 
{

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();

        try {
            System.out.print("Enter Account ID: ");
            int id = sc.nextInt();

            Account acc = dao.getAccount(id);

            if (acc == null) {
                System.out.println("Account not found");
                return;
            }

            System.out.println("Welcome " + acc.getName());

            int choice;

            do {
                System.out.println("\n1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        Account updatedAcc = dao.getAccount(id);
                        System.out.println("Balance: " + updatedAcc.getBalance());
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        double dep = sc.nextDouble();
                        dao.deposit(id, dep);
                        System.out.println("Amount deposited");
                        break;

                    case 3:
                        System.out.print("Enter amount: ");
                        double wit = sc.nextDouble();
                        dao.withdraw(id, wit);
                        break;

                    case 4:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while (choice != 4);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
