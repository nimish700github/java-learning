package XcodeXNishchal_LogicBuilding.WithLoops.Phase3ForLoop;

import java.util.Scanner;

public class _13_SumOfAllFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int n = sc.nextInt();
        if(n<0)
            n = -n;
        for (int i = 1; i <= n; i++) {
            if(n%i == 0) {
                System.out.println(i);
                sum += i;
            }
        }
        System.out.println("Sum of all factors of "+ n +" is: "+ sum);
    }
}
