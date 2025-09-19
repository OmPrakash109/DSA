package Recursion;

public class Print1ToN {
    //Print numbers from 1 to N
    public static void print(int n) {

        //base case
        if(n == 0)
        {
            return;
        }
        print(n-1); //first recursive case
        System.out.println(n); // then print so that print statment starts during the course of backtracking so it will start printing from 1

    }

    public static void main(String[] args) {
        int n = 5;
        print(n);
    }
}
