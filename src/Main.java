import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        DataSource dataSource = createDataSource();
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("Uspješno ste spojeni na bazu!");
            //preimenovanje države
            Statement stmt = connection.createStatement();
        /*    String drzava = "Croatia";
            String sql = "UPDATE Drzava SET Naziv='" + drzava + "' WHERE idDrzava=" + 19;
            String sql1 = String.format("UPDATE Drzava SET Naziv='%s' WHERE idDrzava=" + 19, drzava);

            int rowsAffected = stmt.executeUpdate(sql);*/
            int rowsAffected = stmt.executeUpdate("UPDATE Drzava SET Naziv='Croatia' WHERE idDrzava=19");
            System.out.println("Država uspješno preimenovana!" + rowsAffected);


            //dohvaćanje svih država
            ResultSet resultSet = stmt.executeQuery("SELECT idDrzava, Naziv FROM Drzava");
            while (resultSet.next()) {
                System.out.printf("%d %s\n", resultSet.getInt("idDrzava"), resultSet.getString("Naziv"));
            }
            resultSet.close();
            stmt.close();
            connection.close();

        } catch (SQLException e) {
            System.err.println("Greška pri spajanju na bazu!");
            e.printStackTrace();
        }
    }

    //unos nove države
    //izmjena države

    private static DataSource createDataSource()
    {
        SQLServerDataSource ds = new SQLServerDataSource();
        ds.setServerName("localhost");
        ds.setDatabaseName("AdventureWorksOBP");
        ds.setUser("sa");
        ds.setPassword("SQL");
        ds.setEncrypt(false);
        return ds;

    }

}