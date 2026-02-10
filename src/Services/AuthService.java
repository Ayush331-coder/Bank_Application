package Services;

import com.jdbc.JDBCConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class AuthService {

	public boolean login(int customerId, String password) {
		try {
			Connection con = JDBCConnection.getConnection();
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(
					"SELECT * FROM customers WHERE customer_id=" + customerId + " AND password='" + password + "'");

			boolean success = rs.next();

			rs.close();
			st.close();
			con.close();

			return success;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}
