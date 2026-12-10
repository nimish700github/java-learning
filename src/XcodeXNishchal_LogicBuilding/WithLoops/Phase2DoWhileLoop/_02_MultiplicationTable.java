package XcodeXNishchal_LogicBuilding.WithLoops.Phase2DoWhileLoop;

import java.util.Scanner;

public class _02_MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i =1;
        do {
            System.out.println(n+"*"+i+"="+n*i);
            i++;
        }
        while (i<=10);
    }
}
