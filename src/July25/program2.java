package July25;

public class program2 {

        public static void main(String[] args) {
            String address=null; int totalAmount =78080 ,discount=0; int items[] = {7,8};
            System.out.println("Check Exception process..");

            try {
                double mrp = totalAmount/discount;
                System.out.println(mrp);
            } catch (ArithmeticException e) {
                System.out.println("ArithmeticException ");
            }

            try {
                System.out.println(address.length()); // May cause NullPointerException
            } catch (NullPointerException e) {
                System.out.println("NullPointerException ");
            }

            try {
               int totalItems = items[3];
                System.out.println(totalItems);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("ArrayIndexOutOfBoundsException ");
            }
        }
}



//    public static void main(String[] args) {
//        System.out.println("Let's make some chai... ☕");
//
//        try {
//            boilWater(100, 0); // ➤ Division by zero
//        } catch (ArithmeticException e) {
//            System.out.println("🔥 Oops! Gas flame divided by zero: " + e.getMessage());
//        } finally {
//            System.out.println("✅ Whether it boiled or not, switching off the gas! (finally)");
//        }
//
//        try {
//            addMilk(null); // ➤ NullPointerException
//        } catch (NullPointerException e) {
//            System.out.println("🥛 Oops! Tried adding a null milk object: " + e.getMessage());
//        } finally {
//            System.out.println("✅ Washed the milk pan anyway (finally)");
//        }
//
//        try {
//            addMasala(); // ➤ ArrayIndexOutOfBoundsException
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("🧂 Masala Dabba overflowed! " + e.getMessage());
//        } finally {
//            System.out.println("✅ Cleaned up spilled masala (finally)");
//        }
//
//        try {
//            serveChai(0); // ➤ Custom throw/throws
//        } catch (Exception e) {
//            System.out.println("☕ Can't serve chai: " + e.getMessage());
//        } finally {
//            System.out.println("✅ Tray wiped clean (finally)");
//        }
//
//        System.out.println("\nChai process done ✅💖");
//    }
//
//    // ❌ May throw ArithmeticException
//    static void boilWater(int water, int flame) {
//        int boilTime = water / flame; // Division by zero
//        System.out.println("Water boiling time: " + boilTime + " seconds");
//    }
//
//    // ❌ May throw NullPointerException
//    static void addMilk(String milkType) {
//        System.out.println("Adding milk: " + milkType.toUpperCase()); // milkType is null
//    }
//
//    // ❌ May throw ArrayIndexOutOfBoundsException
//    static void addMasala() {
//        String[] spices = {"Ginger", "Cardamom", "Clove"};
//        System.out.println("Adding secret masala: " + spices[3]); // Index out of range
//    }
//
//    // ✅ Demonstrates throw + throws
//    static void serveChai(int cups) throws Exception {
//        if (cups == 0) {
//            throw new Exception("No cups available to serve chai!");
//        }
//        System.out.println("Serving " + cups + " cups of chai ☕");
//    }
//}
//
