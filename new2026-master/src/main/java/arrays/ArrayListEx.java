package arrays;

import java.util.ArrayList;

public class ArrayListEx {
    public static void main(String[] args) {
        ArrayList<String> namesOfStudents = new ArrayList<>();
        namesOfStudents.add("Amina");
        namesOfStudents.add("Ali");
        namesOfStudents.add("Dina");

        //System.out.println(namesOfStudents.get(0)); //если только одно имя
        for (int i = 0; i < namesOfStudents.size(); i++) { //если печатаем все элементы
            System.out.println(namesOfStudents.get(i));
        }
    }
}
