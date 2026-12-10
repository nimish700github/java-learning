package XcodeXNishchal_LogicBuilding.WithLoops.ForLoopPhase3;

import java.util.Scanner;

public class _12_AllFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<0)
            n = -n;
        for (int i = 1; i <= n; i++) {
            if(n%i == 0)
                System.out.println(i);
        }
    }
}
