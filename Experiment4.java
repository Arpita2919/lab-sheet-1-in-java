import java.util.Scanner;
public class Experiment4 {
    int a;
    int b;
    int c;
    public static int findLargest(int a, int b, int c) {
        if(a>=b && a>=c){
            return a;
        }else if(b>=a && b>=c){
            return b;
        }else{
            return c;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Experiment4 obj=new Experiment4();
        // Input three numbers
        System.out.println("Enter the 1st no.: ");
        obj.a = sc.nextInt();
        System.out.println("Enter the 2nd no.: ");
        obj.b = sc.nextInt();
        System.out.println("Enter the 3rd no.: ");
        obj.c = sc.nextInt();

        // Find and print largest
        System.out.println("largest : "+findLargest(obj.a,obj. b,obj. c));

    }
}
