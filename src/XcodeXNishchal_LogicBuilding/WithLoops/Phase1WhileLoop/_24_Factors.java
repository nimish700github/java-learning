package XcodeXNishchal_LogicBuilding.WithLoops.Phase1WhileLoop;

import java.util.Scanner;

public class _24_Factors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 1;
        if (n <= 0)
            System.out.println("Enter a positive num");
        else {
            System.out.println("Factors of " + n + " are");
            while(i<=n){
                if (n%i==0)
                    System.out.println(i + " ");
                i++;
            }
        }
    }
}
