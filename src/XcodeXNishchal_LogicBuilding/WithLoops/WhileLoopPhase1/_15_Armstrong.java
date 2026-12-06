package XcodeXNishchal_LogicBuilding.WithLoops.WhileLoopPhase1;

import java.util.Scanner;

public class _15_Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, org, temp;
        int count = 0;
        int sum = 0;
        System.out.println("Enter a num: ");
        num = sc.nextInt();
        org = num;
        temp = num;

        if(temp == 0)
            count=1;
        while(temp>0){
            count++;
            temp = temp/10;
        }
        temp = num;
        while(temp>0){
            int digit = temp%10;

            int power = 1;
            int i = 1;

            while(i<=count){
                power *= digit;
                i++;
            }
            sum += power;
            temp /= 10;
        }
        if(num<0)
            System.out.println("Please enter a positive Num");
        else if (sum == org) {
            System.out.println(num + " Its an Armstrong num");
        }
        else System.out.println("Not an Armstrong num");
    }
}
