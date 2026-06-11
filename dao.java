package dao; 
import java.sql.Connection; 
import java.sql.DriverManager; 
public class dao { 
static Connection con; 
public static Connection getConnection() { 
try { 
if (con == null) { 
Class.forName("com.mysql.cj.jdbc.Driver"); 
con = DriverManager.getConnection( 
"jdbc:mysql://localhost:3306/ipl_db", 
"root", 
"Jyothika@415" 
); 
} 
} catch (Exception e) { 
e.printStackTrace(); 
} 
return con;
}
}