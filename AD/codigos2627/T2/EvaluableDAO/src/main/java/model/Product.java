package model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    private String title;
    private String description;
    private String category;
    private double price;

    public void showData() {
        System.out.println(title + " " + price);
    }

    public String toCSV() {
        return String.format("%s,%s,%s,%f", title, description, category, price);
    }

    public static Product toProduct(String[] data) {
        return new Product(data[0], data[1], data[2], Double.parseDouble(data[3]));
    }

}
