import controller.APIController;
import controller.Tienda;
import model.Product;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // APIController apiController = new APIController();
        // apiController.getAll().forEach(Product::showData);
        // apiController.getById(87).showData();
        Tienda tienda = new Tienda();
        // tienda.buscarProducto(4000);
        // tienda.importarProductos();
        // tienda.buscarProductoByCategory("asd");
        // tienda.exportProducts();
        tienda.exportProducts();


    }
}
