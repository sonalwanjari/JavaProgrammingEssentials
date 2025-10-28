package July24;
 class toStringExample{
     public static void main(String[] args) {
         String game = "Chess";
         String strG = game.toString();
         System.out.println(strG); // Chess
     }
 }

public class ObjectClassMethods {
    public static void main(String[] args) {
                String a = new String("Hello");  // Created using 'new' keyword → stored in heap (separate memory)
                String b = new String("Hello");  // Another object in heap → different memory location
                String c = "Hello";  // String literal → stored in String constant pool
                String d = "Hello";  // Reuses the same literal from pool → same memory as 'c'
                // Compares memory references (different objects in heap)
                System.out.println(a == b); // false (a and b point to different memory)
                // Compares content (characters inside the string)
                System.out.println(a.equals(b)); // true (content is same: "Hello")
                // Compares memory references (both c and d point to same object in string pool)
                System.out.println(c == d); // true (string literals are pooled)
                // Compares content
                System.out.println(c.equals(d)); // true (same content)
            }
        }

class waitExample{
    public static void main(String[] args) {
    }
}


