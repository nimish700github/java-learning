package XcodeXNishchal_LogicBuilding.WithLoops.Phase4NestedLoop;

import java.util.Scanner;

public class _06_NumberTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(a +" ");
                a+=1;
            }
            System.out.println();
        }
    }
}
