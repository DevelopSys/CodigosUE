package dao;

import database.DBConnection;
import database.Schema;
import model.Product;
import model.ProductResponse;

import javax.print.DocFlavor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {


    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    // INSERT
    public void insertProduct(Product product) {
        try (Connection connection = DBConnection.getConnection()) {
            String sql = String.format("INSERT INTO %s (%s,%s,%s,%s) VALUES (?,?,?,?)"
                    , Schema.TAB_PRODUCT, Schema.COL_TITLE, Schema.COL_DESCRIPTION, Schema.COL_PRICE, Schema.COL_CATEGORY);
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, product.getTitle());
            preparedStatement.setString(2, product.getDescription().replaceAll(","," "));
            preparedStatement.setDouble(3, product.getPrice());
            preparedStatement.setString(4, product.getCategory());
            preparedStatement.execute();
            // la conexion esta cerrada
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // UPDATE

    // DELETE

    // SELECT
    public List<Product> getByCategory(String category){
        List<Product> list = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection()){

            String sql = String.format("SELECT * FROM %s WHERE %s = ?", Schema.TAB_PRODUCT, Schema.COL_CATEGORY);
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,category);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                String title = resultSet.getString(Schema.COL_TITLE);
                String description = resultSet.getString(Schema.COL_DESCRIPTION);
                String categoryBd = resultSet.getString(Schema.COL_CATEGORY);
                double price = resultSet.getDouble(Schema.COL_PRICE);
                list.add(new Product(title,description,categoryBd,price));
            }

            // conexion queda cerrada
        } catch (SQLException e) {
            System.out.println("Error en la query");
        }

        return list;
    }
    public List<Product> getAll(){
        List<Product> list = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection()){

            String sql = String.format("SELECT * FROM %s", Schema.TAB_PRODUCT);
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                String title = resultSet.getString(Schema.COL_TITLE);
                String description = resultSet.getString(Schema.COL_DESCRIPTION);
                String categoryBd = resultSet.getString(Schema.COL_CATEGORY);
                double price = resultSet.getDouble(Schema.COL_PRICE);
                list.add(new Product(title,description,categoryBd,price));
            }

            // conexion queda cerrada
        } catch (SQLException e) {
            System.out.println("Error en la query");
        }

        return list;
    }

}
