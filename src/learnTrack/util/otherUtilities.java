package learnTrack.util;

import learnTrack.exception.InvalidInput;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class otherUtilities {
    public static List<String> courses(String course) {
        List<String> courseList = new ArrayList<>();
        for (String x : course.split("")) {
            courseList.add(x);
        }
        return courseList;
    }

    public static int validateInput(Scanner sc) throws InvalidInput {
        if (!sc.hasNextInt()) {
            sc.next();
            throw new InvalidInput(" Invalid input: numbers only allowed");
        }
        int value = sc.nextInt();
        sc.nextLine(); // consume newline
        return value;
    }
}
