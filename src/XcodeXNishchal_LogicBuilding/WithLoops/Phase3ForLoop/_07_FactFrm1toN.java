package XcodeXNishchal_LogicBuilding.WithLoops.Phase3ForLoop;

import java.util.Scanner;

public class _07_FactFrm1toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j<=i; j++){
                fact *= j;
            }
            System.out.println(fact);
            fact = 1;
        }
    }
}
