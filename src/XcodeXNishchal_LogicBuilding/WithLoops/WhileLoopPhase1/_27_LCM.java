package XcodeXNishchal_LogicBuilding.WithLoops.WhileLoopPhase1;

import java.util.Scanner;

public class _27_LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1=sc.nextInt();
        int num2= sc.nextInt();

        int max;
        if(num1>num2){
            max = num1;
        }
        else{
            max = num2;
        }
        int LCM = max;
        while(true){
            if(LCM%num1==0 && LCM%num2==0){
                break;
            }
            LCM++;
        }
        System.out.println("LCM: "+LCM);
    }
}
