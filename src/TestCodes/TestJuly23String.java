package TestCodes;

public class TestJuly23String {

    public static void main(String[] args) {
        // a. Using Character Array
        char[] arr1 = {'S','o','n','a','l'};String str1 = new String(arr1);System.out.println(str1);

        // b. Using new Keyword
        String str2 = new String ("Monal"); System.out.println(str2);

        // c. Using String Literal
        String str3 = "Monal";System.out.println(str3);

        // d. Using String Literal
        String str4 = "Monal";System.out.println(str4);

        //e. Using char Array
        char[] arr2 = {'M','o','n','a','l'};String str5 = new String(arr2);System.out.println(str5);


        // Comparison
        //  == to check memory reference.
        boolean comp1 = (str2==str1); // since str1 and str2 are created using 'NEW'
        // both new keywords force the creation of new objects in different memory locations on the heap.
        System.out.println(comp1); // hence the output is false

        //  .equals() is used to check actual string content(texts)
        boolean comp2 = (str2.equals(str3)); // this check the actual content (text) of two String objects.
        // str2 and str3 both have different String names
        System.out.println(comp2); // hence the output is false

        System.out.println(str3.equals(str4));
        System.out.println(str3==str4);
        System.out.println(str2==str3); //Monal==Monal, because both Strings are created using different mechanism
        System.out.println(str1==str5); // False, because they are created using 'NEW'(heap)

    }
}

