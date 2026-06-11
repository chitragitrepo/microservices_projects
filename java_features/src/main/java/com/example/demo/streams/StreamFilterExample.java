package com.example.demo.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamFilterExample {
    public static void main(String[] args) {

        List<Product> listOfProductPriceGreaterThan_50K = new ArrayList<>();

        for(Product product:getAllProducts()){
            if(product.getPrice() > 50000){
                listOfProductPriceGreaterThan_50K.add(product);
            }
        }
        for (Product product:listOfProductPriceGreaterThan_50K){
            System.out.println("products whose price is greater that 50k");
            System.out.println(product);
        }

        // by using a stream API
//        List<Product> listUsingStream = getAllProducts().stream()
//                                .filter(product -> product.getPrice()>50000f)
//                                .collect(Collectors.toList());

        System.out.println("Products price greater that 50K by using streams");
        getAllProducts().stream()
                .filter(product -> product.getPrice()>50000f)
                .collect(Collectors.toList()).forEach(System.out::println);


        //listUsingStream.forEach(System.out::println);
    }


    private static List<Product> getAllProducts(){

        List<Product> productList = new ArrayList<>();
        productList.add(new Product(1, "Dell", 23456f));
        productList.add(new Product(2, "Lenovo", 100008f));
        productList.add(new Product(3, "HP", 15678f));
        productList.add(new Product(4, "Aces", 678904f));
        productList.add(new Product(5, "Apple", 6721f));

        return productList;
    }
}

class Product{
    private int id;
    private String name;
    private  float price;

    public Product(int id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }



}
