package July23;

public class StringCreation {
    public static void main(String[] args) {

        // a. Using Character Array
        char[] arr1 = {'S','o','n','a','l'}; String str1 = new String(arr1);
        System.out.println("\nUsing Character Array str1 = "+str1);

        // b. Using new Keyword
        String str2 = new String ("Sonal"); System.out.println("Using NEW keyword str2 = "+str2);

        // c. Using String Literal
        String str3a = "Sonal" ; System.out.println("Using String Literals str3a = "+str3a);
        String str3b = "Draws"; System.out.println("Using String Literals str3b = "+ str3b);

        // d. Using String Literal (lower case)
        String str4 = "draws" ; System.out.println("Using String Literals (lower case) str4 = "+str4);


        // Comparison
        //  == to check memory reference.
        System.out.println("1) str2==str1 : " +(str2==str1));
        // str1 and str2 are created using 'NEW',
        // both new keywords force the creation of new objects in different memory locations on the heap
        System.out.println("2) str2==str3a : " +(str2==str3a));
        // str2 is created using NEW and str3a is created using String Literals
        // because both Strings are created using different mechanism
        // >> hence the output is false for both

        //  .equals() is used to check actual string content(texts)
        System.out.println("3) str2.equals(str3a) : " +str2.equals(str3a));
        //True >> because .equals is only checking the content
        System.out.println("4) str2.equals(str3b) : "+str2.equals(str3b));
        // this check the actual content (text) of two String objects.
        // str2 and str3 both have different String name >> hence the output is false

        // comparing upper and lower case
        System.out.println("5) str4==str3b : "+(str4== str3b));
        System.out.println("6) str4.equals(str3b) : "+ str4.equals(str3b));
        // Both are false due to Up/Lw Case
    }
}
