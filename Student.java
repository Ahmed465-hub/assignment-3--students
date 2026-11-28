import java.util.Scanner;

public class Student {

    private String name;
    private float[] grades;

    static Student[] students = new Student[5];

    public void setname(String name) {
        this.name = name;
    }

    public String getname() {
        return name;
    }

    public void setgrades(float[] grades) {

    this.grades = grades;
}

    public float[] getgrades() {
        return grades;
    }

    public char gradelatter(float grade) {
        if (grade >= 85) {
            return 'A';
        } else if (grade >= 75) {
            return 'B';
        } else if (grade >= 65) {
            return 'C';
        } else if (grade >= 50) {
            return 'D';
        } else {
            return 'F';
        }
    }

    public int countPassedStudents() {

    int count = 0;

    for (int i = 0; i < students.length; i++) {

        boolean passed = true;

        for (int j = 0; j < 3; j++) {

            if (students[i].getgrades()[j] < 50) {
                passed = false;
                break;
            }
        }

        if (passed) {
            count++;
        }
    }

    return count;
}
public void showStatistics() {

    for (int j = 0; j < 3; j++) {

        float sum = 0;
        float highest = students[0].getgrades()[j];

        for (int i = 0; i < students.length; i++) {

            float grade = students[i].getgrades()[j];

            sum += grade;

            if (grade > highest) {
                highest = grade;
            }
        }

        float average = sum / students.length;

        System.out.println("\nSubject " + (j + 1));
        System.out.println("Average: " + average);
        System.out.println("Highest Grade: " + highest);
    }
}
    public void showNames() {
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].getname());
        }
    }

    public void showGrades() {
        for (int i = 0; i < students.length; i++) {
            System.out.println("Student: " + students[i].getname());
            for (int j = 0; j < 3; j++) {
                float grade = students[i].getgrades()[j];
                System.out.println("subject " + (j + 1) + grade +
                        gradelatter(grade));
            }
        }
    }

    public void searchName(String name) {
        boolean found = false;

        for (int i = 0; i < students.length; i++) {
            if (students[i].getname().equalsIgnoreCase(name)) {
                System.out.println("Student Found: " + students[i].getname());
                for (int j = 0; j < 3; j++) {
                    System.out.println("Subject " + (j + 1) + ": "
                            + students[i].grades[j]);
                }
                found = true;
                break;
            } else {
                System.out.println("Student not found.");
            }
        }
    }
    // public int CountPassed(){

    // }

}
