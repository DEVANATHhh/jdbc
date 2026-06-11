import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;



public class payment {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("The payment is found");
        }
        catch(ClassNotFoundException e){
            throw new RuntimeException(e);
        }

        String url="jdbc:mysql://localhost:3306/payment";
        String user="root";
        String password="vibgor";
        String sqlQuery="INSERT INTO payments VALUES('online','sbi bank','UBIN07653',6000.04,false)";
        Connection connect=null;
        Statement statement=null;

        try {
            connect=DriverManager.getConnection(url,user,password);
            statement= connect.createStatement();

            statement.execute(sqlQuery);
            System.out.println("data is insertted");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        finally {
            if(Objects.nonNull(connect)){
                try {
                    connect.close();
                }catch (SQLException e){
                    throw new RuntimeException(e);
                }
            }


            if(Objects.nonNull(statement)){
                try {
                statement.close();
                    }catch (SQLException e){
                throw new RuntimeException(e);

            }
        }

        }







    }
}