package XcodeXNishchal_LogicBuilding.WithLoops.WhileLoopPhase1;

import java.util.Scanner;

public class _20_SumOfFibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int first =0, second =1, next;
        int i =1;
        int sum = 0;
        if(n<=0)
            System.out.println("please enter a positive number.");
        else {
            System.out.println("Fibonacci series");
            while(i<=n)
            {
                System.out.println(first + " ");
                sum = sum + first;
                next = first + second;
                first = second;
                second = next;
                i++;
            }
            System.out.println("\nSum of Fibonacci series: " + sum);
        }
    }
}
