package XcodeXNishchal_LogicBuilding.WithLoops.Phase4NestedLoop;

import java.util.Scanner;

public class _03_CountFactors1toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count=0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Factors of "+ i +" are: ");
            for (int j = 1; j <= n; j++) {
                if(i%j==0) {
                    count++;
                System.out.print(" "+j+" ");
                }
            }
            System.out.println();
            System.out.println("Number of factors of "+ i +" is: "+ count);
            count = 0;
        }
    }
}
