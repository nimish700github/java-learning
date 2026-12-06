package XcodeXNishchal_LogicBuilding.WithLoops.doWhileLoopPhase2;

import java.util.Scanner;

public class _04PrntLargestNumUntill0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int max = 0;
        int n;
        boolean first = true;

        do {
            n = sc.nextInt();

            if (n != 0) {

                if (first || n > max) {
                    max = n;
                    first = false;
                }
            }

        } while (n != 0);

        if (first) {
            System.out.println("No numbers were entered.");
        } else {
            System.out.println("Largest number = " + max);
        }
    }
}
