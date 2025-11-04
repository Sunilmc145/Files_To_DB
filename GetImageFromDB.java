package RaghuSir.FilesToDB;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.sql.*;

public class GetImageFromDB {
    public static void main(String[] args) throws ClassNotFoundException, Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");

        String sql = "select * from myphoto";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        int x = 0;
        while (rs.next()) {
            System.out.println("Employee Name : " + rs.getString(1));
            InputStream io = rs.getBinaryStream(2);
            FileOutputStream fo = new FileOutputStream("sunil" + x + ".png");
            x++;

            int i = io.read();
            while (i != -1) {
                fo.write(i);
                i = io.read();
            }
            fo.close();
        }
        System.out.println("Successfully retrieved");
        con.close();
}

}
