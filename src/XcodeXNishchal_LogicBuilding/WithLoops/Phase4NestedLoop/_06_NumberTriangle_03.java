package XcodeXNishchal_LogicBuilding.WithLoops.Phase4NestedLoop;

import java.util.Scanner;

public class _06_NumberTriangle_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j +" ");
            }
            System.out.println();
        }
    }
}
