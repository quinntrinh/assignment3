package Lecture5;

import java.util.Random;
import java.util.Scanner;

public class Bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int randomNumber = rand.nextInt(100) + 1;
        int guess;

        while (true) {
            System.out.print("Nhap so ban doan: ");
            guess = sc.nextInt();

            if (guess == randomNumber) {
                System.out.println("Chuc mung ban da doan dung!");
                break;
            } else if (guess < randomNumber) {
                System.out.println("Nho hon");
            } else {
                System.out.println("Lon hon");
            }
        }
    }
}

