import java.util.Scanner;

public class Main{
    public static void main(String[] args){
    Car car = new Car("BMW","Blue",10000);
    car.setColor("Red");
    car.setPrice(5000);
    System.out.println(car.getModel() +" "+ car.getColor() +" "+ car.getPrice());
    }
}


