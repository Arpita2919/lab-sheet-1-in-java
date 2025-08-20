import java.util.Scanner;
public class Experiment2 {
    int a;
    int b;
    public static void performOperations(int a, int b) {
        int sum=a+b;
        int SUB=a-b;
        int pro=a*b;
        int quo=a/b;
        System.out.println("SUM: "+sum);
        System.out.println("DIFFERENCE: "+SUB);
        System.out.println("PRODUCT: "+pro);
        System.out.println("QUOTIENT: "+quo);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Experiment2 obj=new Experiment2();
        System.out.println("Enter the value of a: ");
        obj.a=sc.nextInt();
        System.out.println("Enter the value od b: ");
        obj.b=sc.nextInt();

        performOperations(obj.a,obj.b);
    }
    

    
}
