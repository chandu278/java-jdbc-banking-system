package model;

public class Account {
    private long accountNo;
    private double balance;
    private String account_Type;
    private String name;


    public Account( long accountNo, String name, String account_Type, double balance)
    {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
        this.account_Type = account_Type;

    }


    //GETTERS
    public long getAccountNo() {
        return accountNo;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccount_Type() {
        return account_Type;
    }

    public String getName() {
        return name;
    }

    //SETTERS
    public void  setBalance(double balance) {
        this.balance = balance;
    }

    public void  setAccountNo(long accountNo) {
        this.accountNo = accountNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAccount_Type(String account_Type) {
       this.account_Type = account_Type;
    }
}

