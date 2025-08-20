import java.util.Scanner;
public class Experiment1 {
    String name;
    int age;
    public static void displayUserInfo(String name, int age) {
        if(age<120 && name.length()<50){

             System.out.println("Hello "+name+","+"you are "+age+" years old");
        }
        else{

            System.out.println("invalid ");
        } 
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);

       Experiment1 obj1=new Experiment1();
       System.out.println("Enter name of first person: ");
       obj1.name=sc.nextLine();
       System.out.println("Enter age of first person: ");
       obj1.age=sc.nextInt();
       sc.nextLine();

       Experiment1 obj2=new Experiment1();
       System.out.println("Enter name of second person: ");
       obj2.name=sc.nextLine();
       System.out.println("Enter age of second person: ");
       obj2.age=sc.nextInt();

     //  obj1.name="arpita";
     //  obj1.age=24;

       displayUserInfo(obj1.name, obj1.age);
       displayUserInfo(obj2.name, obj2.age);
    }
}
