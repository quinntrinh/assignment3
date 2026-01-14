package Lecture5;

import java.util.Random;
import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        double randomNumber = rand.nextDouble() * 99 + 1; 

        System.out.print("Nhap so thuc: ");
        double userNumber = sc.nextDouble();

        System.out.println("So ngau nhien: " + randomNumber);

        if (userNumber > randomNumber) {
            System.out.println("So ban nhap lon hon so ngau nhien");
        } else if (userNumber < randomNumber) {
            System.out.println("So ban nhap nho hon so ngau nhien");
        } else {
            System.out.println("S ban nhap bang so ngau nhien");
        }
    }
}

