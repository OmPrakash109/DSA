package Intro_to_lang_qs;

import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double tempInFeh =  sc.nextDouble();  // test with 206
        double tempInCel = ((tempInFeh - 32) * 5)/9;
        System.out.println(tempInCel);
        System.out.println(Math.round(tempInCel));
        System.out.println(Math.round(tempInCel * 10) / 10.0);
        System.out.println(Math.round(tempInCel * 100.0)/100.0);
        System.out.println(Math.ceil(tempInCel));
        System.out.println(Math.floor(tempInCel));
    }
}
