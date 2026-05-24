package dao;

import exception.AccountNotFoundException;
import exception.*;

import util.DBConnection;
import model.Account;
import java.sql.Connection;
import java.sql.*;

public class AccountDAOImpl implements AccountDAO {
    public void createAccount(Account a) {
        String query = "insert into account (account_no,name,balance,account_type) values(?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, a.getAccountNo());
            ps.setString(2, a.getName());
            ps.setDouble(3, a.getBalance());
            ps.setString(4, a.getAccount_Type());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.print(e.getMessage());
        }
    }

    public void deposit(long account_no, double amount) throws AccountNotFoundException {
        String query = "select balance from account where account_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, account_no);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String qu = "update account set balance=balance+? where account_no=?";
                PreparedStatement ps2 = con.prepareStatement(qu);
                ps2.setDouble(1, amount);
                ps2.setLong(2, account_no);
                ps2.executeUpdate();

            } else {
                throw new AccountNotFoundException("Account not found");
            }
        } catch (SQLException e) {
            System.out.print(e.getMessage());
        }
    }

    public void withdraw(long account_no, double amount) throws AccountNotFoundException, InSufficientBalanceException {
        String query = "select balance from account where account_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setLong(1, account_no);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {

                double balance = rs.getDouble("balance");

                if (balance < amount) {
                    throw new InSufficientBalanceException("Insufficient Balance");
                }
                String update_query = "update account set balance=balance-? where account_no=?";
                PreparedStatement ps2 = con.prepareStatement(update_query);
                ps2.setDouble(1, amount);
                ps2.setLong(2, account_no);
                ps2.executeUpdate();

            }

            else  {
                throw new AccountNotFoundException("Account Not found");
            }

        } catch (SQLException e) {
            System.out.print(e.getMessage());
        }


    }

    public double checkBalance(long account_no) throws AccountNotFoundException {
        String query = "select * from account where account_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, account_no);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (SQLException e) {
            System.out.print(e.getMessage());
        }
        throw new AccountNotFoundException("Account not found");
    }

    public void deleteAccount(long account_no) throws AccountNotFoundException {
        String query = "delete from account where account_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, account_no);
            int row = ps.executeUpdate();
            if (row == 0) {
                throw new AccountNotFoundException("Account not found");
            }
        } catch (SQLException e) {
            System.out.print(e.getMessage());
        }
    }

    public Account viewAccountDetails(long account_no) throws AccountNotFoundException {
        String query = "select * from account where account_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, account_no);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Account a = new Account(
                        rs.getLong("account_no"),
                        rs.getString("name"),
                        rs.getString("account_type"),
                        rs.getDouble("balance"));

                return a;

            }

        } catch (SQLException e) {
            System.out.print(e.getMessage());
        }
        throw new AccountNotFoundException("Account not found");
    }

    public void transferMoney(long from_account, long to_account, double amount) throws  InSufficientBalanceException, AccountNotFoundException {
        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);


            String from_query = "SELECT balance from account WHERE account_no=?";
            PreparedStatement ps1 = con.prepareStatement(from_query);
            ps1.setLong(1, from_account);
            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next())
                throw new AccountNotFoundException("Sender Account not found");

            double balance = rs1.getDouble("balance");


            String to_query = "select account_no from account where account_no=?";
            PreparedStatement ps2 = con.prepareStatement(to_query);
            ps2.setLong(1, to_account);
            ResultSet rs2 = ps2.executeQuery();

            if (!rs2.next())
                throw new AccountNotFoundException("Receiver Account not found");


            if (balance < amount)
                throw new InSufficientBalanceException("Insufficient Balance");


            String deduct_query = "update account set balance = balance - ? where account_no=?";
            PreparedStatement ps3 = con.prepareStatement(deduct_query);
            ps3.setDouble(1, amount);
            ps3.setLong(2, from_account);
            ps3.executeUpdate();


            String add_query = "update account set balance = balance + ? where account_no=?";
            PreparedStatement ps4 = con.prepareStatement(add_query);
            ps4.setDouble(1, amount);
            ps4.setLong(2, to_account);
            ps4.executeUpdate();


            con.commit();


        } catch (SQLException e) {
            try {
                if (con != null)
                    con.rollback();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            throw new RuntimeException(e.getMessage());
        }
    }
}