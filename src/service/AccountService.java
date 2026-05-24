package service;

import dao.AccountDAO;
import dao.AccountDAOImpl;
import exception.*;
import model.Account;



public class AccountService {
    private final AccountDAO accountDAO;
    public AccountService() {
        accountDAO=new AccountDAOImpl();
    }
    public void createAccount(Account account) throws InvalidArgumentException,InSufficientBalanceException
    {

        if (account.getBalance() <= 0) {
            throw new InSufficientBalanceException("Balance must be greater than 0");
        }

        if (account.getAccount_Type() == null ||
                account.getAccount_Type().trim().isEmpty()) {
            throw new InvalidArgumentException("Account type cannot be empty");
        }

        accountDAO.createAccount(account);
    }
    public void deposit(long account_no, double amount) throws AccountNotFoundException
    {
        if(amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        accountDAO.deposit(account_no, amount);
    }
    public void withdraw(long account_no,double amount) throws InvalidArgumentException,InSufficientBalanceException,AccountNotFoundException
    {
        if(amount <= 0)
        {
            throw new InvalidArgumentException("Amount must be greater than 0");
        }
        accountDAO.withdraw(account_no, amount);
    }

    public double  checkBalance(long account_no) throws AccountNotFoundException
    {
        return accountDAO.checkBalance(account_no);

    }

    public Account viewAccountDetails(long account_no) throws AccountNotFoundException
    {

        return accountDAO.viewAccountDetails(account_no);
    }
    public void deleteAccount(long account_no) throws AccountNotFoundException,IllegalArgumentException
    {
        if(account_no<=0)
        {
            throw new IllegalArgumentException("Account number must be positive");
        }
        accountDAO.deleteAccount(account_no);
    }

    public void transferMoney(long from_account,long to_account,double amount) throws AccountNotFoundException,InSufficientBalanceException,AccountNotFoundException
    {

        if(amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        if(from_account == to_account)
            throw new IllegalArgumentException("Same account not allowed");
        accountDAO.transferMoney(from_account,to_account,amount);
    }
    }


