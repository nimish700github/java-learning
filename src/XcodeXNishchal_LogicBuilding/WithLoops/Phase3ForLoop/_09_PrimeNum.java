package XcodeXNishchal_LogicBuilding.WithLoops.Phase3ForLoop;

import java.util.Scanner;

public class _09_PrimeNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        boolean flag = true;
        for (int i = 2; i <= n-1 ; i++) {
            if (n%i == 0){
                flag = false;
                break;
            }
        }
        if(flag == false)System.out.println("Composite Num");
        if(flag == true)System.out.println("Prime Num");
    }
}
