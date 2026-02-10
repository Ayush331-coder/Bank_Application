package Services;

import com.jdbc.JDBCConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class BankService {

    // CREATE ACCOUNT
    public void createAccount(int accNo, int customerId, double balance) {
        try {
            Connection con = JDBCConnection.getConnection();
            Statement st = con.createStatement();

            // Check if customer exists
            ResultSet rs = st.executeQuery("SELECT * FROM customers WHERE customer_id=" + customerId);
            if (!rs.next()) {
                System.out.println("Customer ID " + customerId + " does not exist. Create customer first!");
                rs.close();
                st.close();
                con.close();
                return;
            }
            rs.close();

            // Insert account
            st.executeUpdate("INSERT INTO accounts VALUES(" + accNo + "," + customerId + "," + balance + ")");
            System.out.println("Account Created Successfully");

            st.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW ACCOUNT
    public void viewAccount(int accNo) {
        try {
            Connection con = JDBCConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM accounts WHERE account_number=" + accNo);
            if (rs.next()) {
                System.out.println("Account Number: " + rs.getInt(1));
                System.out.println("Customer ID  : " + rs.getInt(2));
                System.out.println("Balance      : " + rs.getDouble(3));
            } else {
                System.out.println("Account Not Found");
            }
            rs.close();
            st.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DEPOSIT
    public void deposit(int accNo, double amount) {
        try {
            Connection con = JDBCConnection.getConnection();
            Statement st = con.createStatement();

            // Update balance
            st.executeUpdate("UPDATE accounts SET balance = balance + " + amount + " WHERE account_number=" + accNo);

            // Insert transaction
            Statement st2 = con.createStatement(); // separate statement
            st2.executeUpdate("INSERT INTO transactions(account_number,type,amount) VALUES(" + accNo + ",'DEPOSIT'," + amount + ")");
            st2.close();

            System.out.println("Deposit Successful");

            st.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // WITHDRAW
    public void withdraw(int accNo, double amount) {
        try {
            Connection con = JDBCConnection.getConnection();
            Statement st = con.createStatement();

            // Step 1: Get current balance
            ResultSet rs = st.executeQuery("SELECT balance FROM accounts WHERE account_number=" + accNo);

            if (rs.next()) {
                double current = rs.getDouble(1);

                if (current >= amount) {
                    // Step 2: Use separate statement for updates
                    Statement stUpdate = con.createStatement();
                    stUpdate.executeUpdate("UPDATE accounts SET balance = balance - " + amount + " WHERE account_number=" + accNo);
                    stUpdate.executeUpdate("INSERT INTO transactions(account_number,type,amount) VALUES(" + accNo + ",'WITHDRAW'," + amount + ")");
                    stUpdate.close();

                    System.out.println("Withdrawal Successful");
                } else {
                    System.out.println("Insufficient Balance");
                }
            } else {
                System.out.println("Account Not Found");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

