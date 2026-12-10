package XcodeXNishchal_LogicBuilding.WithLoops.Phase1WhileLoop;

import java.util.Scanner;

public class _06_SumofNnatualNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        while(n >= 1){
            sum += n;
            n--;
        }
        System.out.println(sum);
    }
}
