package XcodeXNishchal_LogicBuilding.WithLoops.WhileLoopPhase1;

import java.util.Scanner;

public class _21_Square1toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int i =1, sq = 0;
        while (i <= n)
        {
            sq = i*i;
            System.out.println(sq);
            i++;
        }
    }
}
