package XcodeXNishchal_LogicBuilding.WithLoops.doWhileLoopPhase2;

import java.util.Scanner;

public class _10_FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int first = 0, second = 1, next;
        int i = 1;
        if (n <= 0)
            System.out.println("please enter a positive number.");
        else {
            System.out.println("Fibonacci series");
            do {
                System.out.println(first + " ");
                next = first + second;
                first = second;
                second = next;
                i++;
            } while (i <= n);
        }
    }
}
