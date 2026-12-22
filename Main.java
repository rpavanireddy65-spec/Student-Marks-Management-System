import java.util.Scanner;
import java.util.ArrayList;

class Student {

String name;  
int rollNumber;  
int[] marks = new int[5];  

// Constructor  
Student(String name, int rollNumber, int[] marks) {  
    this.name = name;  
    this.rollNumber = rollNumber;  
    this.marks = marks;  
}  

// Calculate total marks  
int calculateTotal() {  
    int total = 0;  

    for (int mark : marks) {  
        total += mark;  
    }  

    return total;  
}  

// Calculate percentage  
double calculatePercentage() {  
    return calculateTotal() / 5.0;  
}  

// Calculate grade  
String calculateGrade() {  

    double percentage = calculatePercentage();  

    if (percentage >= 90) {  
        return "A";  
    } else if (percentage >= 75) {  
        return "B";  
    } else if (percentage >= 60) {  
        return "C";  
    } else if (percentage >= 40) {  
        return "D";  
    } else {  
        return "F";  
    }  
}

}

public class Main {

public static void main(String[] args) {  

    Scanner sc = new Scanner(System.in);  

    ArrayList<Student> students = new ArrayList<>();  

    System.out.print("Enter number of students: ");  
    int n = sc.nextInt();  
    sc.nextLine();  

    // Read student details  
    for (int i = 0; i < n; i++) {  

        System.out.println("\nEnter details of Student " + (i + 1));  

        System.out.print("Enter name: ");  
        String name = sc.nextLine();  

        System.out.print("Enter Roll Number: ");  
        int rollNumber = sc.nextInt();  

        int[] marks = new int[5];  

        // Read and validate marks  
        for (int j = 0; j < 5; j++) {  

            while (true) {  

                System.out.print("Enter marks for Subject "  
                        + (j + 1) + ": ");  

                int mark = sc.nextInt();  

                if (mark >= 0 && mark <= 100) {  
                    marks[j] = mark;  
                    break;  
                } else {  
                    System.out.println(  
                            "Invalid marks! Enter marks between 0 and 100.");  
                }  
            }  
        }  

        sc.nextLine();  

        Student student = new Student(name, rollNumber, marks);  

        students.add(student);  
    }  

    // Print student report table  
    System.out.println("\n========== STUDENT REPORT ==========");  

    System.out.printf("%-15s %-12s %-10s %-12s %-10s\n",  
            "Name", "Roll No", "Total", "Percentage", "Grade");  

    System.out.println(  
            "------------------------------------------------------------");  

    Student topper = students.get(0);  

    for (Student student : students) {  

        System.out.printf("%-15s %-12d %-10d %-12.2f %-10s\n",  
                student.name,  
                student.rollNumber,  
                student.calculateTotal(),  
                student.calculatePercentage(),  
                student.calculateGrade());  

        // Find class topper  
        if (student.calculateTotal() > topper.calculateTotal()) {  
            topper = student;  
        }  
    }  

    // Display topper  
    System.out.println("\n========== CLASS TOPPER ==========");  
    System.out.println("Name: " + topper.name);  
    System.out.println("Roll Number: " + topper.rollNumber);  
    System.out.println("Total Marks: " + topper.calculateTotal());  
    System.out.println("Percentage: " + topper.calculatePercentage());  
    System.out.println("Grade: " + topper.calculateGrade());  

    // Search student by roll number  
    System.out.print("\nEnter Roll Number to Search: ");  
    int searchRoll = sc.nextInt();  

    boolean found = false;  

    for (Student student : students) {  

        if (student.rollNumber == searchRoll) {  

            System.out.println("\nStudent Found!");  
            System.out.println("Name: " + student.name);  
            System.out.println("Roll Number: " + student.rollNumber);  
            System.out.println("Total: " + student.calculateTotal());  
            System.out.println("Percentage: "  
                    + student.calculatePercentage());  
            System.out.println("Grade: " + student.calculateGrade());  

            found = true;  
            break;  
        }  
    }  

    if (!found) {  
        System.out.println("Student not found!");  
    }  

    sc.close();  
}

}