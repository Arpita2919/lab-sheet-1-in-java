import java.util.Scanner;
public class Experiment3 {
    int n;
    public static String checkEvenOdd(int n){  //jb void k jgh string use krenge tho return krte h
        if(n%2==0){
            return "EVEN";
        }
        else{
            return "ODD";
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Experiment3 obj=new Experiment3();
        System.out.println("Enter the value of n: ");
        obj.n=sc.nextInt();

       System.out.println(checkEvenOdd(obj.n));
    }

    
}
