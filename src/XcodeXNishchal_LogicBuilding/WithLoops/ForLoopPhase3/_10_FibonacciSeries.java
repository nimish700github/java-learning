package XcodeXNishchal_LogicBuilding.WithLoops.ForLoopPhase3;

import java.util.Scanner;

public class _10_FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int first = 0, next =0;
        int second = 1;
        for (int i = 1; i <= n; i++) {
            System.out.println(first + " ");
            next = first + second;
            first = second;
            second = next;
        }
    }
}
