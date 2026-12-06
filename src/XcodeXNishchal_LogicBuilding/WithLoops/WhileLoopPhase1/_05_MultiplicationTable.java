package XcodeXNishchal_LogicBuilding.WithLoops.WhileLoopPhase1;

import java.util.Scanner;

public class _05_MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
         int i = 1;
         while (i <= 10){
             System.out.println(n+ "X"+ i+ "="+ n * i);
             i++;
         }
    }
}
