package com.bank;
import java.sql.*;

public class AccountDAO 
{
	public Account getAccount(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM accounts WHERE id=?"
        );
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Account(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getDouble("balance")
            );
        }
        return null;
    }

    public void deposit(int id, double amount) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE accounts SET balance = balance + ? WHERE id=?"
        );
        ps.setDouble(1, amount);
        ps.setInt(2, id);
        ps.executeUpdate();
    }
    public void withdraw(int id, double amount) throws Exception {
        Connection con = DBConnection.getConnection();

        // Step 1: Check balance
        String checkQuery = "SELECT balance FROM accounts WHERE id=?";
        PreparedStatement ps1 = con.prepareStatement(checkQuery);
        ps1.setInt(1, id);

        ResultSet rs = ps1.executeQuery();

        if (rs.next()) {
            double balance = rs.getDouble("balance");

            if (balance >= amount) {
                // Step 2: Update balance
                String updateQuery = "UPDATE accounts SET balance = balance - ? WHERE id=?";
                PreparedStatement ps2 = con.prepareStatement(updateQuery);
                ps2.setDouble(1, amount);
                ps2.setInt(2, id);
                ps2.executeUpdate();

                System.out.println("Withdrawal successful");
            } else {
                System.out.println("Insufficient balance");
            }
        }
    }
}
