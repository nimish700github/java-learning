package XcodeXNishchal_LogicBuilding.WithLoops.Phase3ForLoop;

import java.util.Scanner;

public class _05_MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(n+"*"+i+"="+n*i);
        }
    }
}
