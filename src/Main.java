import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String url="jdbc:oracle:thin:@localhost:1521:xe";
        String user="RIBERA";
        String password="ribera";
        Scanner sc=new Scanner(System.in);

        System.out.println("Ingrese la letra especifica:");
        String letra =sc.nextLine();
        try (Connection conn = DriverManager.getConnection(url,user,password)){
            String sql="SELECT * FROM empleado2 WHERE nombre LIKE ?";

            PreparedStatement preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setString(1,"%"+ letra +"%");

            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                int id=resultSet.getInt("id");
                String nombre=resultSet.getString("nombre");
                double salario=resultSet.getDouble("salario");
                System.out.println(id+" "+nombre+" "+salario);
            }
        }catch (SQLException e){
            System.out.println("ERROR: "+e.getMessage());
        }
    }
}
