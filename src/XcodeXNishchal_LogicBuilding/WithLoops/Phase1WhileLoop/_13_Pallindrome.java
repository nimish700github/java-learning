package XcodeXNishchal_LogicBuilding.WithLoops.Phase1WhileLoop;

import java.util.Scanner;

public class _13_Pallindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int org = n;
        int rev = 0;
        while(n != 0){
            rev *= 10;
            rev += n%10;
            n/=10;
        }
        if(org == rev)
            System.out.println(org + " is pallindrome.");
        else System.out.println(org+ " is not pallindrome");
    }
}
