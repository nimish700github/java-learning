package GFGdsa.If_Else;

import java.util.Scanner;

public class ProfitOrLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Cp: ");
        int CP = sc.nextInt();
        System.out.print("Enter Sp: ");
        int SP = sc.nextInt();
        int profit, loss;
        profit = SP-CP;
        loss = CP-SP;
        if (SP > CP ){
            System.out.println("Profit: " + profit + "\tprofit%: " + (profit*100)/CP+"%");
        } else if (SP == CP) {
            System.out.println("No profit no loss");

        } else{
            System.out.println("Loss: " + loss + "\tloss%: " + (loss*100)/SP+"%");
        }
    }
}
