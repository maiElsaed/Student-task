import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner input = new Scanner(System.in);
    public static boolean isIdUsed(Student[] students, int id) {

        for (Student student : students) {

            if (student != null && student.getId() == id) {
                return true;
            }
        }

        return false;
    }

    public static double validGrade() {
        double grade;
        do{
            grade = input.nextDouble();
            if(grade < 0 || grade > 100) {
                System.out.print("Enter an number between 0 and 100: ");

            }else {
                break;
            }
        }while(true);

        return grade;
    }
    public static void studentsStatus(Student[] students) {
        int count = 0;
        for (Student student : students) {
            if (student.getStatus().equals("Pass")) {
                count++;
                student.displayInfo();
                System.out.print("++++++++++++++++++++++++++++++++++++++++++++++++++");
            }
        }
        if (count ==0) {
            System.out.println("No students passed");
        }
    }

    public static void numberOfStudentPassedAndFailed(Student[] students) {
        int passed = 0;
        int failed = 0;
        for (Student student : students) {
            if (student.getStatus().equals("Pass")) {
                passed++;
            }else  {
                failed++;
            }
        }
        System.out.println("Number of students passed: " + passed);
        System.out.println("Number of students failed: " + failed);
    }

    public static void studentWithHighestAverage(Student[] students) {
        double max = students[0].getAverage();
        int index = 0;
        for (int i = 1; i<students.length; i++) {
            if(students[i].getAverage() > max) {
                max = students[i].getAverage();
                index = i;
            }
        }
        System.out.println("Highest Average is " + max);
        System.out.println("Student with Highest average is" );
        students[index].displayInfo();
    }
    public static void searchForSpecificStudent(Student[] students) {
        System.out.println("enter the student id that you want to display :");
        int id = input.nextInt();
        if(!isIdUsed(students, id)) {
            System.out.print("the student id that you want to display isn't exist :");
        }else {
            for (Student student : students) {
                if(student.getId() == id) {
                    student.displayInfo();
                    break;
                }
            }
        }
    }
    public static void updateSpecificStudentGrades(Student[] students) {
        System.out.println("enter the student id that you want to update its grades :");
        int id = input.nextInt();
        if(!isIdUsed(students, id)) {
            System.out.print("the student id that you want to update its grades isn't exist :");
        }else {
            System.out.println("enter the Math Grade :");
            double math = validGrade();
            System.out.println("enter the Science Grade :");
            double Science =validGrade();
            for (Student student : students) {
                if(student.getId() == id) {
                    student.setScienceGrade(Science);
                    student.setMathGrade(math);
                    break;
                }
            }
        }

    }
    public static void displayAllSudentsInfo(Student[] students) {
        System.out.println("the number of student is :"+ Student.getStudentCount());
        System.out.println("the student information that exist is :");
        for (Student student : students) {
            student.displayInfo();
            System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        }

    }
    public static void displayMenu() {
        System.out.println("\n========== STUDENT MENU ==========");
        System.out.println("1. Display all students");
        System.out.println("2. Search by ID");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }
    public static void menue( Student[] students){

        int choice;

        do {
            displayMenu();
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    displayAllSudentsInfo(students);
                    break;

                case 2:
                    searchForSpecificStudent(students);
                    break;

                case 3:
                    updateSpecificStudentGrades(students);
                    break;

                case 4:
                    studentWithHighestAverage(students);
                    break;

                case 5:
                    studentsStatus(students);
                    break;

                case 6:
                    numberOfStudentPassedAndFailed(students);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }


        } while (choice != 0);

    }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


        int numOfStudents;
        System.out.print("Enter number of students: ");
        while (true) {

            numOfStudents = input.nextInt();
            if (numOfStudents > 0) {
                break;
            }
            System.out.print("Enter valid number please : ");
        }

        Student[]students = new Student[numOfStudents];
        int id;String name;double mathGrade,scienceGrade;
        boolean flag = false;
        for (int i = 0; i < numOfStudents; i++) {
            System.out.println("Please enter details of "+(i + 1) +" Student :" );

            do {
                System.out.println("Enter student ID: ");
                id = input.nextInt();

                if (isIdUsed(students, id)) {
                    System.out.println("This ID already exists! Enter another ID.");
                }

            } while (isIdUsed(students, id));

            System.out.println("Name: ");
            name = input.next();
            System.out.println("Math Grade: ");
            mathGrade=validGrade();

            System.out.println("Science Grade: ");
            scienceGrade = validGrade();
            students[i] = new Student(id,name,mathGrade,scienceGrade);

        }

        menue(students);


    }
}