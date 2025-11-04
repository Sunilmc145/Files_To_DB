package RaghuSir.FilesToDB;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertFileToDB {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");

        String sql = "INSERT INTO student VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, 101);
        ps.setString(2, "Sunil");

        File file = new File("C:\\Users\\sunil\\OneDrive\\Desktop\\MuthuSir\\MultiThreading.txt");

        FileInputStream fis = new FileInputStream(file);

        ps.setBinaryStream(3, fis, (int) file.length());

        int row = ps.executeUpdate();

        System.out.println(row + " record inserted successfully.");

        fis.close();
        con.close();
    }
}

//CREATE TABLE student (
//        id NUMBER,
//        name VARCHAR2(50),
//file_data CLOB
//);