package XcodeXNishchal_LogicBuilding.WithLoops.Phase4NestedLoop;

import java.util.Scanner;

public class _08_AllPythagoreanTripletsUpToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int a = 1; a <= n; a++) {
            for (int b = a + 1; b <= n; b++) {
                for (int c = b + 1; c <= n; c++) {
                    if (a * a + b * b == c * c) {
                        System.out.println(a + ", " + b + ", " + c);
                    }
                }
            }
        }
    }
}
