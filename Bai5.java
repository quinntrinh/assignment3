package Lecture5;

import java.util.Random;
import java.util.Scanner;

public class Bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int randomNumber = rand.nextInt(10) + 1; 
        int guess;
        int count = 0;

        do {
            System.out.print("Nhap so: ");
            guess = sc.nextInt();
            count++;
        } while (guess != randomNumber);

        System.out.println("Ban doan dung sau " + count + " lan!");
    }
}
