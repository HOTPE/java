import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class Main{
    public static void main(String[] args) {
        Product<String, Double> product = new Product<>("banana", 3.14);
        System.out.println(product.getItem());
        System.out.println(product.getPrice());

    }
}


