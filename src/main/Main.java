package main;

import java.security.SecureRandom;

import exception.AccountNotFoundException;
import exception.InSufficientBalanceException;
import exception.InvalidArgumentException;


import model.Account;
import service.AccountService;
import java.util.*;


public class Main {
    public static void main(String[] args) {
        long accountNo;
        double balance;
        String accountType,name;
        AccountService as=new AccountService();

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Bank Management System");
        while (true) {
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View Account Details");
            System.out.println("6. Delete Account");
            System.out.println("7. Transfer Money");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice:");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    SecureRandom sr = new SecureRandom();
                    System.out.println("***** Welcome To Creation Of Account *****");
                     accountNo = 100000000000L+(Math.abs(sr.nextLong()%9000000000L));
                    System.out.print("Enter Account Holder Name:");
                    name=sc.nextLine();
                    System.out.print("Enter The Balance:");
                    balance=sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Account Type:");
                    accountType=sc.nextLine();
                    Account a=new Account(accountNo,name,accountType,balance);
                    try {
                        as.createAccount(a);
                        System.out.println("Account created successfully");
                        System.out.println();
                    }
                    catch (InSufficientBalanceException | InvalidArgumentException e ) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("***** Welcome To Amount Deposit Section *****");
                    System.out.print("Enter Account  Number:");
                    long depo_account_no=sc.nextLong();
                    System.out.print("Enter The Amount to Deposit:" );
                     balance=sc.nextDouble();
                    try {
                        as.deposit(depo_account_no,balance);
                        System.out.println("Amount deposited successfully");
                        System.out.println();

                    } catch (AccountNotFoundException  e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("***** Welcome To Amount Withdrawl Section *****");
                    System.out.print("Enter Account Holder Number:");
                    long with_account_no=sc.nextLong();
                    System.out.print("Enter The Amount to withdraw:" );
                    double withdraw_amount=sc.nextDouble();
                    try
                    {
                        as.withdraw(with_account_no,withdraw_amount);
                        System.out.println("withdraw successful");
                        System.out.println();

                    }
                    catch (InvalidArgumentException| InSufficientBalanceException | AccountNotFoundException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                      System.out.println("***** Welcome To Balance Checking  Section *****");
                      System.out.print("Enter Account Holder Number:");
                      accountNo=sc.nextLong();
                      try
                      {
                          System.out.println("Balance:"+as.checkBalance(accountNo));
                          System.out.println();
                      }
                      catch (AccountNotFoundException e)
                      {
                            System.out.println(e.getMessage());
                      }

                    break;

                case 5:
                    System.out.println("View Account Details");
                    System.out.print("Enter Account Holder Number:");
                    accountNo=sc.nextLong();
                    try {
                        Account acc=as.viewAccountDetails(accountNo);
                        System.out.println("\n===== ACCOUNT DETAILS =====");
                        System.out.println("Account No    :"  +acc.getAccountNo());
                        System.out.println("Name          :"    +acc.getName());
                        System.out.println("Balance       :"    +acc.getBalance());
                        System.out.println("Account_Type  :"    +acc.getAccount_Type());
                        System.out.println("===========================\n");
                    }
                    catch (AccountNotFoundException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    System.out.println("Delete Account");
                    System.out.print("Enter Account  Number:");
                    accountNo=sc.nextLong();
                    try
                    {
                        as.deleteAccount(accountNo);
                        System.out.println("Account deleted successfully");
                        System.out.println();
                    }
                    catch (AccountNotFoundException | IllegalArgumentException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 7:
                    System.out.println("Welcome To Transfer Money Section");
                    System.out.print("Enter From Account  Number:");
                    long from_account_no=sc.nextLong();
                    System.out.print("Enter To Account  Number:");
                    long to_account_no=sc.nextLong();
                    System.out.print("Enter Amount To Transfer:" );
                    balance = sc.nextDouble();
                    try
                    {
                        as.transferMoney(from_account_no,to_account_no,balance);
                        System.out.println("Transfer successful");
                    }
                    catch (InSufficientBalanceException | IllegalArgumentException |AccountNotFoundException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 8:
                    System.out.println("Thanks For Using Banking Management System .....");
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
                    System.out.println("Please Enter A valid Choice From Above ");
                    break;

            }
        }
    }
}