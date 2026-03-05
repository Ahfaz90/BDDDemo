import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class TransactionDemo {

    public static void main(String[] args) throws Exception {
      //  Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/mydb";
        String uname="root";
        String password = "password";
        Connection con = DriverManager.getConnection(url, uname, password);
        Statement st = con.createStatement();
        System.out.println("Data before Transaction");
        System.out.println("------------------");
        ResultSet rs = st.executeQuery("select * from accounts");
        while (rs.next()){
            System.out.println(rs.getString(1)+"---"+rs.getInt(2));
        }
        System.out.println("Transaction begins....");
        con.setAutoCommit(false);
        st.executeUpdate("update accounts set balance=balance-2000 where user='Milan'");
        st.executeUpdate("update accounts set balance=balance+2000 where user='Anushka'");
        System.out.println("Can you please confirm this txn of 2000....[Yes|no]");
        Scanner sc = new Scanner(System.in);
        String option = sc.next();
        if (option.equalsIgnoreCase("yes")){
            con.commit();
            System.out.println("Transaction committed");
        }
        else{
            con.rollback();
            System.out.println("Transaction rolled back");
        }
        System.out.println("data after transaction");
        System.out.println("----------------");
        ResultSet rs1 = st.executeQuery("select * from accounts");
        while(rs1.next()){
            System.out.println(rs1.getString(1)+"......"+rs1.getInt(2));
        }
        con.close();
    }
}
