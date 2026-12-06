package XcodeXNishchal_LogicBuilding.WithLoops.doWhileLoopPhase2;

import java.util.Scanner;

public class _12_MenuDrivenProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Choice;
        do{
            System.out.println("Calculator Menu:");
            System.out.println("To Add press: 1");
            System.out.println("To Sub press: 2");
            System.out.println("To Multiply press: 3");
            System.out.println("To Divide press: 4");
            System.out.println("To Exit: 5");
            System.out.println("Enter Choice: ");
            Choice = sc.nextInt();
            switch(Choice){
                case 1:
                    System.out.println("Enter First number: ");
                    int num1 = sc.nextInt();
                    System.out.println("Enter Second number: ");
                    int num2 = sc.nextInt();
                    System.out.println("Addition "+ (num1 + num2));
                    break;
                case 2:
                    System.out.println("Enter First number: ");
                    int num3 = sc.nextInt();
                    System.out.println("Enter Second number: ");
                    int num4 = sc.nextInt();
                    System.out.println("Subtract "+ (num3 - num4));
                    break;
                case 3:
                    System.out.println("Enter First number: ");
                    int num5 = sc.nextInt();
                    System.out.println("Enter Second number: ");
                    int num6 = sc.nextInt();
                    System.out.println("Multiply "+ (num5 * num6));
                    break;
                case 4:
                    System.out.println("Enter First number: ");
                    int num7 = sc.nextInt();
                    System.out.println("Enter Second number: ");
                    int num8 = sc.nextInt();
                    System.out.println("Divide "+ (num7 / num8));
                    break;
                case 5:
                    System.out.println("Exit");
                    break;
            }
        }while(Choice != 5);
    }
}
