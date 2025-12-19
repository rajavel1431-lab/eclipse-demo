package problems;

import java.util.Scanner;

public class addfirstlastdigit {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("enter the number");
        int number = sc.nextInt();

        int last = number%10;

        while(number > 9){
            number /=10;
        }

        System.out.println("ADD first and last digit of an number:"+(number+last));




    }

}
