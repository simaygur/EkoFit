import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class veritabani {


        private static final String URL = "jdbc:mysql://localhost:3306/ekofit";
        private static final String USER = "root"; // kendi kullanıcı adın
        private static final String PASSWORD = "1234"; // kendi şifren

        public static Connection connect() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
    }

