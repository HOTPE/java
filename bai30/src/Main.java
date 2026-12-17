import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Dog dog1 = new Dog();
        Dog dog2 = new Dog(){
            @Override
            void speak(){
                System.out.println("Scoopy Doo says *Ruh Rah*");
            }
        };
        dog1.speak();
        dog2.speak();
    }
}


