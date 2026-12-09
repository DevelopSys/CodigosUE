package controller;

import model.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileController {

    private String BASE_PATH = "src/main/java/data";

    public void exportProducts(List<Product> list) {

        try (PrintWriter printWriter = new PrintWriter(new FileWriter(new File(BASE_PATH + "/data.csv")))) {
            list.forEach(item -> printWriter.println(item.toCSV()));
            // cerrados todos los flujos
        } catch (IOException e) {
            System.out.println("Error de IO");
        }
    }

    public List<Product> importProducts() {
        List<Product> list = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(BASE_PATH + "/data.csv")))) {

            String linea = null;
            while ((linea = bufferedReader.readLine()) != null) {
                String[] data = linea.split(",");
                list.add(Product.toProduct(data));
            }

            // cerrados todos los flujos
        } catch (IOException e) {
            System.out.println("Error de IO");
        }
        return list;
    }
}
