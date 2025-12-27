package info;
import java.sql.*;

public class Connexion {
  private static String URL = "jdbc:mysql://localhost:3306/rev_bank";
  private static String user = "root";
  private static String passwd = "";
  private static Connection connection = null;

  public static Connection getConnection() {
    try{
      if(connection == null || connection.isClosed()){
        Class.forName("com.mysql.cj.jdbc.Driver");

        connection = DriverManager.getConnection(URL , user , passwd);
        
      }
    }catch(ClassNotFoundException e) {
      System.err.println("pilote introuvable :" + e.getMessage());
    } catch(SQLException e) {
      System.err.println("ERREUR SQL :" + e.getMessage());
    }
    return connection;
  }
}
