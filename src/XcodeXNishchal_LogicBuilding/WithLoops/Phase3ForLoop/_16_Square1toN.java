package XcodeXNishchal_LogicBuilding.WithLoops.Phase3ForLoop;

import java.util.Scanner;

public class _16_Square1toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sqr = 1;
        for (int i = 1; i <= n; i++) {
            sqr = i*i;
            System.out.println(sqr);
        }
    }
}
