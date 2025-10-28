package TestCodes;

import java.util.*;

public class SetExamples {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        Set<String> names2 = new HashSet<>();

        names.add("Ron");
        names.add("Leslie");
        names.add("April");
        names.add("Andy");
        names.add("Andy");
        names.add("Ron");

        System.out.println("Names List : " + names);
        System.out.println("Do we have April ? " + names.contains("April"));

        names.remove("Andy");
        System.out.println("List after removing : " + names);

        System.out.println("List : " + names.size());
    }
}
