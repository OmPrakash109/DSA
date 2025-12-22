package Intro_to_lang_qs;

import java.util.Scanner;

public class AreaPerimeterOfRect {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int breadth = sc.nextInt();

        int area = len * breadth;
        int peri = 2 * (len + breadth);

        System.out.println(area);
        System.out.println(peri);
    }
}
