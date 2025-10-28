package July24;

import java.util.Arrays;

public class StringSpecificMethods{}

// String.length()
class Length {
    public static void main(String[] args) {
        /*          0123456789012345 > index = 15 ∴ length = 16 */
        String k = "Kitkat Chocolate";
        int length = k.length();
        System.out.println("Length of string '"+ k +"' is "+length);
    }
}

// .isEmpty()
class IsEmpty {
    public static void main(String[] args) {
        String k = "    Chocolate";
        boolean empty = k.isEmpty();
        System.out.println(k);
        System.out.println("Is the string empty ? \n>>" +empty);/*OR*/ System.out.println(k.isEmpty());

    }
}

// .trim()
class trimString {
    public static void main(String[] args) {
        String k = "            This is Chocolate";
        String trim = k.trim();
        System.out.println(trim); /*OR*/ System.out.println(k.trim());
    }
}

// .equals() / .equalsIgnoreCase()
class equalsCase {
    public static void main(String[] args) {
        String a = "nestle"; String b = "Nestle";
        boolean eq = a.equals(b); boolean eqC = a.equalsIgnoreCase(b);
        System.out.println("Check if this "+b+ " is same as "+a+" ? "+eq);
        System.out.println("Compare using a.equals(b) for '" +b +"' "+" '"+a +"' ? " +eq);
        System.out.println("Compare using a.equalsIgnoreCase(A) '" +b +"' "+" '"+a +"' ? " +eqC);
    }
}


//+ Operator / concat() / join()
class concatJoin{
    public static void main(String[] args) {
        String f = "Sonal"; String l = "Wanjari"; String p = "Raipur";
        String fullName = f + l; String fl = f.concat(" " +l);
        System.out.println("Using + operator: "+fullName);
        System.out.println("-------");
        System.out.println("Using concat: " +f.concat(" " +l));
        String place = fl.concat(" from ").concat(p);
        System.out.println("Using concat: " +place);
        System.out.println("-------");
        String join = fullName.join(", ", l, p);
        System.out.println("Using Join: " + join);
    }
}

// replace(), replaceFirst(), replaceAll()
class replaceExample {
    public static void main(String[] args) {
        String stat = "Cakes and Chocolates and Churros";
        String rep = stat.replace("and","&");
        System.out.println(rep);
        System.out.println(stat.replaceFirst("and", "+"));
        System.out.println(stat.replaceAll("C", "[C]"));
    }
}

// Search Methods
class searchMethods {
    public static void main(String[] args) {
                    //012345678901234567890123456789012345
        String str = "Cookies & Cream with Cake of choice"; System.out.println("{"+str+"}");
        int index = str.indexOf("Cream");
        int lastindex = str.lastIndexOf("o");
        System.out.println("Index of Cream : "+index);
        System.out.println("Last index of 'o': "+lastindex);
        System.out.println("Index of 'Cookies': " + str.indexOf("Cookies"));
        System.out.println("Last index of 'a': " + str.lastIndexOf('a'));
        System.out.println("Char at 5: " + str.charAt(5));
        System.out.println("Contains 'Cream': " + str.contains("Cream"));
        System.out.println("Starts with 'with': " + str.startsWith("Cake"));
        System.out.println("Ends with 'of': " + str.endsWith("of"));
    }
}

// toUpperCase(), toLowerCase(), toCharArray(), valueOf()
class caseConversion {
    public static void main(String[] args) {
        String item = "Strawberry Shortcake";

        System.out.println(item.toUpperCase());
        System.out.println(item.toLowerCase());

        char[] toChar = item.toCharArray();  // Convert to char array
        System.out.println(Arrays.toString(toChar)); // prints array elements in a readable format with square brackets and commas.

        String value = String.valueOf(item); // String.valueOf(String_name)
        System.out.println(value);
    }
}














