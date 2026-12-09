package controller;

import dao.ProductDAO;
import model.Product;

import java.util.List;
import java.util.Scanner;

public class Tienda {

    // APLICA LA LOGICA DEL NEGOCION
    private ProductDAO productDAO;
    private FileController fileController;

    public Tienda() {
        productDAO = new ProductDAO();
        fileController = new FileController();
    }

    public void importarProductos() {
        // leo del json
        List<Product> list = new APIController().getAll();
        if (list.isEmpty()) {
            System.out.println("No hay datos que insertar, quieres buscar en otro sitio");
        } else {
            // insert db
            list.forEach(item -> productDAO.insertProduct(item));
        }
        // SQL
    }

    public void buscarProductoByCategory(String category) {
        List<Product> list = productDAO.getByCategory(category);
        if (!list.isEmpty()) {
            list.forEach(Product::showData);
            return;
        }

        System.out.println("Los sentimos no tenemos ese tipo de productos");
        Scanner scanner = new Scanner(System.in);
        // quieres buscar otra cagegoria
        System.out.println("Indica una categoria valida");
        String categoria = scanner.next();
        buscarProductoByCategory(categoria);
    }

    public void buscarProductoAPI(int id) {
        Product product = new APIController().getById(id);
        if (product != null) {
            System.out.println("Mostramos el producto");
            product.showData();
            System.out.println("Quires exportar a un CSV");
            // logica de exportacion -> FileController
        } else {
            System.out.println("El producto no existe");
        }
    }

    public void exportProducts(){
        fileController.exportProducts(productDAO.getAll());
    }

    public void importProductCSV(){
        fileController.importProducts().forEach(Product::showData);
    }
}
