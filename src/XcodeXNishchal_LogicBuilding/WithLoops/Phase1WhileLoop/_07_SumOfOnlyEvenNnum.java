package XcodeXNishchal_LogicBuilding.WithLoops.Phase1WhileLoop;

import java.util.Scanner;

public class _07_SumOfOnlyEvenNnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        while(n >= 1){
            if(n%2 == 0){
                sum += n;
            }
                n--;
        }
        System.out.println(sum);
    }
    }

