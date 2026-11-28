import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int mark1, mark2, mark3;

    Student(String name, int rollNo, int mark1, int mark2, int mark3) {
        this.name = name;
        this.rollNo = rollNo;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    void displayResult() {
        int total = mark1 + mark2 + mark3;
        double average = total / 3.0;

        System.out.println("\n--- Student Result ---");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);

        if (mark1 >= 35 && mark2 >= 35 && mark3 >= 35) {
            System.out.println("Result: Pass");

            if (average >= 90)
                System.out.println("Grade: A");
            else if (average >= 75)
                System.out.println("Grade: B");
            else if (average >= 50)
                System.out.println("Grade: C");
            else
                System.out.println("Grade: D");
        } else {
            System.out.println("Result: Fail");
            System.out.println("Grade: F");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter 3 subject marks: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        Student s = new Student(name, rollNo, m1, m2, m3);
        s.displayResult();

        sc.close();
    }
}
