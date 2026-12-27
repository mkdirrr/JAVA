package main;

import entities.Product;
import services.ProductManagement;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class MainProduct {
    public static void main(String[] args) {
        System.out.println("===============================================================");
        System.out.println("GESTION DES PRODUITS (PROSIT 11)");
        System.out.println("===============================================================");

        ProductManagement pm = new ProductManagement();
        List<Product> products = new ArrayList<>();

        products.add(pm.createProduct(() -> new Product(3, "Clavier", 45.0)));
        products.add(pm.createProduct(() -> new Product(1, "Ordinateur", 1200.0)));
        products.add(pm.createProduct(() -> new Product(4, "Souris", 25.5)));
        products.add(pm.createProduct(() -> new Product(2, "Ecran", 320.0)));

        System.out.println("\n--- displayProducts ---");
        pm.displayProducts(products, System.out::println);

        System.out.println("\n--- displayProductsByFilter (prix > 100) ---");
        pm.displayProductsByFilter(products, p -> p.getPrix() > 100, System.out::println);

        System.out.println("\n--- returnProductsNames ---");
        System.out.println(pm.returnProductsNames(products, Product::getNom));

        System.out.println("\n--- sortProductsById ---");
        List<Product> sorted = pm.sortProductsById(products, Comparator.comparingInt(Product::getId));
        pm.displayProducts(sorted, System.out::println);

        System.out.println("\n--- convertToStream (prix <= 50) ---");
        Stream<Product> stream = pm.convertToStream(products);
        stream.filter(p -> p.getPrix() <= 50).forEach(System.out::println);
    }
}
