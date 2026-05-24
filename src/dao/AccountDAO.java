package dao;

import exception.AccountNotFoundException;
import exception.InSufficientBalanceException;
import exception.InvalidArgumentException;
import model.Account;



public interface AccountDAO
{
    void createAccount(Account account);

     void deposit(long account_no,double amount)throws AccountNotFoundException;

     void withdraw(long account_no,double amount) throws InvalidArgumentException,InSufficientBalanceException,AccountNotFoundException;

     double checkBalance(long account_no) throws AccountNotFoundException;

     void deleteAccount(long  account_no) throws AccountNotFoundException;

     Account viewAccountDetails(long account_no) throws AccountNotFoundException;

    void transferMoney(long from_account,long to_account, double amount) throws InSufficientBalanceException,AccountNotFoundException;
}


