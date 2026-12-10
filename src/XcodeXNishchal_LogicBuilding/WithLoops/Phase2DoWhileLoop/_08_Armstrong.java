package XcodeXNishchal_LogicBuilding.WithLoops.Phase2DoWhileLoop;

import java.util.Scanner;

public class _08_Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int temp = num;
        int count = 0;
        int sum = 0;

        do {
            count++;
            temp = temp / 10;
        } while (temp != 0);

        temp = num;

        do {
            int digit = temp % 10;

            int power = 1;
            int i = 1;

            do {
                power = power * digit;
                i++;
            } while (i <= count);

            sum = sum + power;

            temp = temp / 10;

        } while (temp != 0);

        if (num >= 0 && sum == original) {
            System.out.println(original + " is an Armstrong Number.");
        } else {
            System.out.println(original + " is not an Armstrong Number.");
        }
    }
}
