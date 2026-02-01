package Array2D;

import java.util.ArrayList;
import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter student's name:");
        String name = scanner.nextLine();
        ArrayList<String> subjects = new ArrayList<>();

        System.out.println("Enter your subjects: " + "write 'Stop' to finish ");
        while (true){
            String subject=scanner.nextLine();
            if (subject.equals("Stop")){
                break;
            }
            subjects.add(subject);
        }
        ArrayList<Integer> grades = new ArrayList<>();
        System.out.println("Enter grades : ");
        for (int i = 0; i < subjects.size(); i++) {
            System.out.println("Grades for "+subjects.get(i)+": ");
            grades.add(scanner.nextInt());
        }
        if (!grades.isEmpty()){
            double gpa=0;
            for (int grade: grades){
                gpa+=grade;
            }
            double average=gpa/grades.size();
            System.out.println("GPA:"+average);
        }
    }
}
