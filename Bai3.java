package Lecture5;

import java.util.Random;

public class Bai3 {
    public static void main(String[] args) {
        Random rand = new Random();
        int n = rand.nextInt(80 - 3 + 1) + 3; 

        System.out.println("So nhau nhien: " + n);

        if (n % 2 == 0) {
            System.out.println("Day la so chan");
        } else {
            System.out.println("Day la so le");
        }
    }
}

