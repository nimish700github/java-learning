package XcodeXNishchal_LogicBuilding.WithLoops.Phase1WhileLoop;

import java.util.Scanner;

public class _29_LargestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a num: ");
        int num = sc.nextInt();
        int max=0;

        if(num<0)
            num = -num;
        while (num>0){
            int digit = num%10;
            if(digit>max)
                max = digit;
            num = num/10;
        }
        System.out.println("Largest digit: "+max);
    }
}
