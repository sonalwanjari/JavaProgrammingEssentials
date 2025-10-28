package TestCodes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ListArray {
    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();
        HashSet <Integer> nums2 = new HashSet<>();

        nums2.add(20); nums2.add(50); nums2.add(89);

        nums.add(2); nums.add(4); nums.add(56);

       // cant add at index in HashSet >>  nums2.add(1):

        System.out.println(nums2);
        System.out.println(nums);


    }
}