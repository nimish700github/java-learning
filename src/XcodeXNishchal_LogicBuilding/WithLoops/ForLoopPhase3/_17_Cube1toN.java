package XcodeXNishchal_LogicBuilding.WithLoops.ForLoopPhase3;

import java.util.Scanner;

public class _17_Cube1toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cub = 1;
        for (int i = 1; i <= n; i++) {
            cub = i*i*i;
            System.out.println(cub);
        }
    }
}
