package TestCodes;

class TestStaticFinal {
    final String shop;
    final String drink;
     //static String number;
    static int number;
    // static block - runs once when class loads
    static {
        //number = "1800-COFFEE";
        number = 18001800;
        System.out.println("\nWritten first, Prints first \nCustomer care number set to " + number);
    }
    // constructor - assigns final variables
    TestStaticFinal(String shop, String drink) {
        this.shop = shop;
        this.drink = drink;
        System.out.println("\nSecond sout statement, printing 3rd in line\n" +
                "New CoffeeShop added: " + shop + " - Special: " + drink);
    }
    // final method - cannot be overridden
    final void showShopDetails() {
        System.out.println("\nThird sout statement but Prints 4th in line");
        System.out.println("Shop Name: " + shop);
        System.out.println("Drink: " + drink);
        System.out.println("Customer Care: " + number);
    }
    // static method - updates shared info
    static void updateCustomerCare() {
        number++; // cant use this because static belongs to class and not object
        System.out.println("\nWritten as 4th sout but Prints 2nd in Line \nCustomer care updated to: " + number);
    }

    //    static void updateCustomerCare(String newNumber) {
//        number = newNumber; // cant use this because static belongs to class and not object
//        System.out.println("Customer care updated to: " + number);
//    }

}

class main {
    public static void main(String[] args) {

        TestStaticFinal.updateCustomerCare();
        TestStaticFinal showObj = new TestStaticFinal("General Store","Chai");
        showObj.showShopDetails();


    }


}
