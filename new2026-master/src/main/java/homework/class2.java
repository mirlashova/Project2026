package homework;

import java.util.ArrayList;

public class class2 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Amina");
        names.add("Amir");

        for (int i = 0; i < names.size(); i++) { //нужен чтобы пройтись по всему списку
            System.out.println(names.get(i));
        }
    }
}
