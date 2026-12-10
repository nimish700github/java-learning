package XcodeXNishchal_LogicBuilding.WithLoops.Phase2DoWhileLoop;

import java.util.Scanner;

public class _15_SumOfEvenAndOddSeparately {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum1 = 0, sum2 = 0;
        do {
            int digit = n%10;
            if (digit % 2 == 0){
                sum1+=digit;
                n/=10;
            }
            else {
                sum2+=digit;
                n/=10;
            }

        }while(n>0);
        System.out.println("sum of even digits are: "+ sum1);
        System.out.println("sum of odd digits are: "+ sum2);
    }
}
