package Lecture5;

import java.util.Random;

public class Bai2 {
    public static void main(String[] args) {
        Random rand = new Random();
        double randomNumber = rand.nextDouble() * (8.0 - 1.8) + 1.8;
        System.out.println("So thuc ngau nhien: " + randomNumber);
    }
}
