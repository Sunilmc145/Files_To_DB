package RaghuSir.FilesToDB;

import java.io.FileWriter;
import java.io.Reader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class GetFileFromDB {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");

        String sql = "select * from student";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        int x = 0;
        while (rs.next()) {
            System.out.println("Student ID : " + rs.getInt(1));
            System.out.println("Student NAME : " + rs.getString(2));

            Reader re = rs.getCharacterStream(3);
            FileWriter fw = new FileWriter("student" + x + "data.txt");
            x++;

            int i = re.read();
            while (i != -1) {
                fw.write(i);
                i = re.read();
            }
            fw.close();
        }
        System.out.println("Data Retrieved Successfully");
        con.close();
    }

}
