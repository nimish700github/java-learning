package XcodeXNishchal_LogicBuilding.WithLoops.Phase3ForLoop;

import java.util.Scanner;

public class _11_SumOfFibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int first = 0, next =0;
        int second = 1;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            System.out.println(first + " ");
            sum += first;
            next = first + second;
            first = second;
            second = next;
        }
        System.out.println("Sum of Fibonacci Series for first"+n+" terms: "+sum);
    }
}
