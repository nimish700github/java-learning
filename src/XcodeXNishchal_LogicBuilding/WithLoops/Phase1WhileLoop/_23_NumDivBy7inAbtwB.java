package XcodeXNishchal_LogicBuilding.WithLoops.Phase1WhileLoop;

import java.util.Scanner;

public class _23_NumDivBy7inAbtwB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        while(a <= b){
            if(a%7 == 0)
                System.out.println(a);
            a++;
        }
    }
}
