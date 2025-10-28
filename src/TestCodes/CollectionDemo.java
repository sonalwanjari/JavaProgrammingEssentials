package TestCodes;

import java.util.Collection;
import java.util.ArrayList;

public class CollectionDemo {
    public static void main(String[] args) {
        // Collection is an interface, so we can't do: Collection obj = new Collection(); ❌

        // But we can do this because ArrayList implements Collection
//        Collection<String> destination = new ArrayList<>();
//
//        destination.add("Italy");
//        destination.add("Germany");
//
//        System.out.println("Cities: " + destination);

        Collection<Integer> nums = new ArrayList<>();
        nums.add(50); nums.add(60);
        System.out.println(nums);

        Collection<Integer> nums2 = new ArrayList<>();
        nums2.add(90);

        nums.remove(60);

        nums2.addAll(nums);

        System.out.println(nums2);

        nums.removeAll(nums2);
        System.out.println(nums);
        System.out.println(nums2);




    }
}

