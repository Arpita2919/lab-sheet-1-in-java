import java.util.Arrays;
import java.util.Scanner;
public class Experiment5 {
    int[] marks=new int[5]; //instance variable
    public static void calculateGrade(int[] marks) {
        
        int total = Arrays.stream(marks).sum();
        System.out.println("Total: "+total);

        int average=total/marks.length;
         System.out.println("Average: " + average);


        String grade;
        if (average >= 90) grade = "A";
        else if (average >= 75) grade = "B";
        else if (average >= 60) grade = "C";
        else if (average >= 40) grade = "D";
        else grade = "Fail";

        System.out.println("Grade: " + grade);
    
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Experiment5 student1=new Experiment5();

        int[] marks = new int[5];
        System.out.println("enter the marks of 5 subjects: ");
        for (int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
        }

        student1.calculateGrade(marks);
    }
}


    
