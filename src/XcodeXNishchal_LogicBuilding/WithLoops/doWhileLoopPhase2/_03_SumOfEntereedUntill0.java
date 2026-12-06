package XcodeXNishchal_LogicBuilding.WithLoops.doWhileLoopPhase2;

import java.util.Scanner;

public class _03_SumOfEntereedUntill0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int n;
        do {
            n = sc.nextInt();
            sum += n;
        }
        while (n!=0);
        System.out.println(sum);
    }
}
