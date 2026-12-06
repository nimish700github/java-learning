package XcodeXNishchal_LogicBuilding.WithLoops.WhileLoopPhase1;

import java.util.Scanner;

public class _22_Cube1ToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int i =1, cub = 0;
        while (i <= n)
        {
            cub = i*i*i;
            System.out.println(cub);
            i++;
        }
    }
}
