package RaghuSir.FilesToDB;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertImageToDB {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");
        String sql = "INSERT INTO MYPHOTO VALUES (?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "Rama");
        File f1 = new File("C:\\Users\\sunil\\OneDrive\\Pictures\\Saved Pictures\\suni.jpg");
        FileInputStream fis = new FileInputStream(f1);
        ps.setBinaryStream(2,fis,(int)f1.length());
        ps.executeUpdate();
        System.out.println("Stored Susccessfully");

    }
}

//sql Query
//CREATE TABLE MYPHOTO(
//        NAME VARCHAR(30),
//IMAGE BLOB
//);
//
//SELECT * FROM MYPHOTO;