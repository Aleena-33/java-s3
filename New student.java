import java.util.Scanner;

class Student {
String name;
int rollno;
int mark1, mark2, mark3;
double average;

void calculateAverage() {
average = (mark1 + mark2 + mark3) / 3.0;
}

void displayData() {
System.out.println("\n--- Student Details ---");
System.out.println("Name: " + name);
System.out.println("Roll Number: " + rollno);
System.out.println("Average Marks: " + average);
}

public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
Student[] students = new Student[3];

for (int i = 0; i < 3; i++) {
students[i] = new Student();

System.out.println("\nEnter details for Student " + (i + 1) + ":");

System.out.print("Enter student name: ");
students[i].name = scanner.nextLine();

System.out.print("Enter roll number: ");
students[i].rollno = scanner.nextInt();

System.out.print("Enter mark 1: ");
students[i].mark1 = scanner.nextInt();

System.out.print("Enter mark 2: ");
students[i].mark2 = scanner.nextInt();

System.out.print("Enter mark 3: ");
students[i].mark3 = scanner.nextInt();
scanner.nextLine(); // consume leftover newline

students[i].calculateAverage();
}

for (int i = 0; i < 3; i++) {
students[i].displayData();
}

}
}

