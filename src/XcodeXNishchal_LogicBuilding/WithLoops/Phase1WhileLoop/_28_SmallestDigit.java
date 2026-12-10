package XcodeXNishchal_LogicBuilding.WithLoops.Phase1WhileLoop;

import java.util.Scanner;

public class _28_SmallestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a num: ");
        int num = sc.nextInt();
        int min=9;

        if(num<0)
            num = -num;
        while (num>0){
            int digit = num%10;
            if(digit<min)
                min = digit;
            num = num/10;
        }
        System.out.println("Smallest digit: "+min);
    }
}
