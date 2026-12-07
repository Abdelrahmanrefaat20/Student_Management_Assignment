
import java.util.Scanner;


    static Scanner input = new Scanner(System.in);
    void main(String[] args) {


    int numberOfStudents;

    do {
        System.out.print("Enter number of students: ");
        numberOfStudents = input.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Enter a positive number!");
        }

    } while (numberOfStudents <= 0);

    Student[] students = new Student[numberOfStudents];

    for (int i = 0; i < students.length; i++) {

        System.out.println("Student " + (i + 1));

        int id;

        while (true) {

            System.out.print("ID: ");
            id = input.nextInt();

            if (findById(students, i, id) == null) {
                break;
            }

            System.out.println("ID already exists. Try again.");
        }


        input.nextLine();

        System.out.print("Name: ");
        String name = input.nextLine();

        double mathGrade = enterGrade("Math Grade");
        double scienceGrade = enterGrade("Science Grade");

        students[i] = new Student(id, name, mathGrade, scienceGrade);

    }

    int choice;
    do {
        System.out.println("\n===== STUDENT GRADE MANAGER =====");
        System.out.println("1. Display all students");
        System.out.println("2. Search by ID");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
        choice = input.nextInt();
        switch (choice) {

            case 1:
                displayAll(students);
                break;


            case 2:
                searchStudent(students);
                break;

            case 3:
                updateGrades(students);
                break;

            case 4:
                displayHighestAverage(students);
                break;

            case 5:
                displayPassedStudents(students);
                break;

            case 6:
                displayPassFailTotals(students);
                break;

            case 0:
                System.out.println("Program ended.");
                break;

            default:
                System.out.println("Invalid option!");
        }


    } while (choice != 0);
}

    public static Student findById(Student[] students, int limit, int id) {

        for (int i = 0; i < limit; i++) {

            if (students[i] != null && students[i].getId() == id) {
                return students[i];
            }
        }

        return null;
    }

    public static double enterGrade(String subject){
        double grade;
        do {
            System.out.print("Enter " + subject + " grade: ");
            grade = input.nextDouble();

            if (grade < 0 || grade > 100) {
                System.out.println("Grade must be between 0 and 100.");
            }

        } while (grade < 0 || grade > 100);
        return grade;
    }

    public static void  displayAll(Student[] students){
        System.out.println("Registered Students: " + Student.getStudentCount());
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }


    public static Student findStudent(Student[] students, int id) {

        for (int i = 0; i < students.length; i++) {

            if (students[i].getId() == id) {
                return students[i];
            }
        }

        return null;
    }
    public static void  searchStudent(Student[] students) {
        System.out.print("Enter student ID: ");
        int id = input.nextInt();
        Student student = findStudent(students, id);
        if (student != null) {
            student.displayInfo();
        }else  {
            System.out.println("Student with ID " + id + " not found!");
        }


    }
    public static void  updateGrades(Student[] students){
        System.out.print("Enter student ID: ");
        int id = input.nextInt();
        Student student = findStudent(students, id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Updating grades for " + student.getName());
        double mathGrade = enterGrade("Math");
        double scienceGrade = enterGrade("Science");

        student.setMathGrade(mathGrade);
        student.setScienceGrade(scienceGrade);

        System.out.println("Grades updated successfully.");
    }

    public static void  displayHighestAverage(Student[] students){
        Student highest = students[0];
        for (int i = 0; i < students.length; i++) {
           if (students[i].getAverage() > highest.getAverage()) {
               highest = students[i];
           }
        }
        System.out.println("Student with highest average:");
        highest.displayInfo();
    }

    public static void displayPassedStudents(Student[] students) {
        int studentsPassed = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                studentsPassed++;
                students[i].displayInfo();
            }
        }

        if (studentsPassed == 0) {
            System.out.println("No students passed.");
        } else {
            System.out.println("Total passed students: " + studentsPassed);
        }
    }
    public static void displayPassFailTotals(Student[] students) {
        int studentsPassed = 0;
        int studentsFailed = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                studentsPassed++;
            } else {
                studentsFailed++;
            }
        }

        System.out.println("Passed students: " + studentsPassed);
        System.out.println("Failed students: " + studentsFailed);
    }


