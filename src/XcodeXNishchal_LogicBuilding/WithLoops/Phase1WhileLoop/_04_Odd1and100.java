package XcodeXNishchal_LogicBuilding.WithLoops.Phase1WhileLoop;

public class _04_Odd1and100 {
    public static void main(String[] args) {
        int n = 1;
        while (n <= 100){
            if (n%2 != 0)
                System.out.println(n);
            n++;
        }
    }
}
