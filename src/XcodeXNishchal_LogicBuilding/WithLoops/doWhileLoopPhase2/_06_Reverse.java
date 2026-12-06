package XcodeXNishchal_LogicBuilding.WithLoops.doWhileLoopPhase2;

import java.util.Scanner;

public class _06_Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int rev = 0;
        do {
            rev *= 10;
            rev += num%10;
            num /= 10;
        } while (num != 0);
        System.out.println(rev);
    }
}
