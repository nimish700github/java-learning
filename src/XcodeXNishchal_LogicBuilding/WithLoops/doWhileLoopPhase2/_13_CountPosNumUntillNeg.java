package XcodeXNishchal_LogicBuilding.WithLoops.doWhileLoopPhase2;

import java.util.Scanner;

public class _13_CountPosNumUntillNeg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count=0;
        int n;
        do {
            n = sc.nextInt();
            if (n > 0) {
                count++;
            }
        }while (n>0);
        System.out.println(count);
    }
}
