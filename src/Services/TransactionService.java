package Services;

import com.jdbc.JDBCConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TransactionService {

    public void showTransactions(int accNo) {
        try {
            Connection con = JDBCConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM transactions WHERE account_number=" + accNo);
            while (rs.next()) { // same as your style
                System.out.println(rs.getInt(1) + " " + rs.getInt(2) + " " + rs.getString(3) + " " + rs.getDouble(4) + " " + rs.getTimestamp(5));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

