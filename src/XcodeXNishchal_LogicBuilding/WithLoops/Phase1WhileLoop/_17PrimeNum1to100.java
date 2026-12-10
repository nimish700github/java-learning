package XcodeXNishchal_LogicBuilding.WithLoops.Phase1WhileLoop;

public class _17PrimeNum1to100 {
    public static void main(String[] args) {
        int num = 2;
        while(num <= 100){
            int i = 2;
            int count = 0;
            while (i<num){
                if(num % i == 0){
                    count++;
                    break;
                }
                i++;
            }
            if(count==0){
                System.out.println(num + " ");
            }
            num++;
        }
    }
}
