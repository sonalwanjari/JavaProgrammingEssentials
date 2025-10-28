package July28;
//try, catch & throw
public class ExceptionsOfJava {
    static class Standard {
        public static void main(String[] args) {
            int totalPrice = 100, numberOfItems = 0;

//            if (numberOfItems == 0) {
//                throw new IllegalArgumentException("No items in cart - Printed using THROW");
//            }
//Now below try-catch block will execute after commenting the throw exception.
            try {
                int pricePerItem = totalPrice / numberOfItems;
                System.out.println("Price per Item is " + pricePerItem);
            } catch (ArithmeticException e) {
                System.out.println("No Items detected in Cart");
            }

            try {
                int total = totalPrice / numberOfItems;
                System.out.println(total);
            } catch (ArithmeticException e) {
                System.out.println("Using e.getMessage to print the exception " +
                        "message -> " + e.getMessage());
            }

        }
    }
}

//    static class Throws {
//            // Check if items exist — else throw exception
//            static void totalItems(int noOfItem) throws Exception {
//                if (noOfItem == 0) {
//                    throw new Exception("No items in cart");
//                }
//            }
//
//            public static void main(String[] args) {
//                int pricePerItemItem = 12;
//                int noOfItem = 0;
//                try {
//                    // First validate item count
//                    totalItems(noOfItem);
//                    // Now safely calculate
//                    int total = pricePerItemItem * noOfItem;
//                    System.out.println("Total bill: " + total);
//
//                } catch (Exception e) {
//                    System.out.println("Cart Error: " + e.getMessage());
//                }
//            }
//        }
//
//
//    }
//
