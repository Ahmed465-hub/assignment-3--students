import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {

            Student.students[i] = new Student();

            System.out.print("Enter student " + (i + 1) + " name: ");
            String name = input.nextLine();

            Student.students[i].setname(name);

            float[] grades = new float[3];

            for (int j = 0; j < 3; j++) {

                System.out.print("Enter grade for subject " + (j + 1) + ": ");
                grades[j] = input.nextFloat();

                while (grades[j] < 0 || grades[j] > 100) {

                    System.out.print("Enter grade again: ");
                    grades[j] = input.nextFloat();
                }
            }

            Student.students[i].setgrades(grades);

            input.nextLine();
        }

        

        int choice;

        do {

            System.out.println("\n===== Student Grade Management System =====");
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students.");
            System.out.println("5. Show Subject Statistics.");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    Student.students[0].showNames();
                    break;

                case 2:
                    Student.students[0].showGrades();
                    break;

                case 3:
                    System.out.print("Enter student name: ");
                    String name = input.nextLine();

                    Student.students[0].searchName(name);
                    break;

                case 4:
                    System.out.println("Passed Students: "
                            + Student.students[0].countPassedStudents());
                    break;

                case 5:
                    Student.students[0].showStatistics();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        input.close();
    }
}

  
