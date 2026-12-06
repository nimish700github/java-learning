package Loops;

import javax.security.sasl.SaslClient;
import java.util.Scanner;

public class CompositeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        for (int i = 2; i <= n-1 ; i++) {
            if (n%i == 0){
                System.out.println("Composite num");
                break;
            }
        }
    }
}
