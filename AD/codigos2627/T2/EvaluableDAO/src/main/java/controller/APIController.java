package controller;

import com.google.gson.Gson;
import model.Product;
import model.ProductResponse;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class APIController {

    // pregunta JSON -> List -> BaseDAtos

    private String BASE_URL = "https://dummyjson.com/products";
    private HttpClient cliente;
    private HttpRequest request;
    private HttpResponse<String> response;
    private Gson gson;
    public List<Product> getAll() {
        gson = new Gson();
        List<Product> list = new ArrayList<>();
        cliente = HttpClient.newHttpClient();
        request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();
        try {
            response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
            JSONObject jsonObject = new JSONObject(response.body().toString());
            ProductResponse productResponse = gson.fromJson(jsonObject.toString(), ProductResponse.class);
            return productResponse.getProducts();
        } catch (IOException e) {
            System.out.println("Error en la conexion");
        } catch (InterruptedException e) {
            System.out.println("Error en la conexion");
        }


        return list;
    }
    public Product getById(int id) {
        gson = new Gson();
        cliente = HttpClient.newHttpClient();
        request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL+"/"+id))
                .GET()
                .build();
        try {
            response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
            JSONObject jsonObject = new JSONObject(response.body().toString());
            Product productResponse = gson.fromJson(jsonObject.toString(), Product.class);
            return productResponse;
        } catch (IOException e) {
            System.out.println("Error en la conexion");
        } catch (InterruptedException e) {
            System.out.println("Error en la conexion");
        }


        return null;
    }
}
