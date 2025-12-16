import java.util.Scanner;

public class StudentInfoSystem {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String studentName1 = "Hasmi";
        int studentAge1 = 20;
        double studentMarks1 = 40.0;

        String studentName2 = "Myth";
        int studentAge2 = 20;
        double studentMarks2 = 40.0;

        String studentName3 = "Alli";
        int studentAge3 = 20;
        double studentMarks3 = 40.0;

        System.out.println("Student 1 Details:");
        System.out.println("Name: " + studentName1);
        System.out.println("Age: " + studentAge1);
        System.out.println("Marks: " + studentMarks1);

        System.out.println("Student 2 Details:");
        System.out.println("Name: " + studentName2);
        System.out.println("Age: " + studentAge2);
        System.out.println("Marks: " + studentMarks2);

        System.out.println("Student 3 Details:");
        System.out.println("Name: " + studentName3);
        System.out.println("Age: " + studentAge3);
        System.out.println("Marks: " + studentMarks3);

        double totalMarks = studentMarks1 + studentMarks2 + studentMarks3;
        double averageMarks = totalMarks / 3;

        System.out.println("Total Marks of all students: " + totalMarks);
        System.out.println("Average Marks: " + averageMarks);
    }
}