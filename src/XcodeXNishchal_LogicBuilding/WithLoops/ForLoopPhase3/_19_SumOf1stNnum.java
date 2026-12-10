package XcodeXNishchal_LogicBuilding.WithLoops.ForLoopPhase3;

import java.util.Scanner;

public class _19_SumOf1stNnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum=0;
        for (int i = 1; i <=n ; i++) {
            sum += i;
        }
        System.out.println(sum);
    }
}
