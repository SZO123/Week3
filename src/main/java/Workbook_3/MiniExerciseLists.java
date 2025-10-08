package Workbook_3;

import java.util.ArrayList;
import java.util.List;

public class MiniExerciseLists {
    public static void main(String[] args) {

        List<String> friends = new ArrayList<>();
        friends.add("Mike");
        friends.add("Sam");
        friends.add("Tommy");
        friends.add("Jay");
        friends.add("Tony");
        friends.add("Vic");
        friends.remove(2);

        for (String friend : friends) {
            System.out.println(friends);
        }

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);
        numbers.add(8);
        numbers.add(9);
        numbers.add(10);

        int sum = 0;

        for (int i = 0; i < numbers.size(); i++) {
            sum += numbers.get(i);

        }
        System.out.println("The sum of all the numbers in the list is: " + sum);

        for (int i = 0; i < numbers.size(); i++) {
            int multiply = numbers.get(i) * 2;
            numbers.set(i, multiply);


        }
        System.out.println("New list after multiplying all the number by 2: " + numbers);
    }
}