/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cashier;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Alvin
 */
public class ConnectDB {
    public static Connection Connect(){
        try {
            Connection conn = null;
            Class.forName("org.apache.derby.jdbc.ClientDriver").newInstance();
            String url = "jdbc:derby://localhost:1527/CASHIER_DATABASE;create=true";
            conn = DriverManager.getConnection(url,"cashier","cashier");
            System.out.println("Connected");
            return conn;
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(null, e);
            return null;
        }
    }
}
