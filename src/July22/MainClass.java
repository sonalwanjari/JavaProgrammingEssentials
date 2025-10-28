package July22;

class MainClass {

    // final variables - fixed for each shop
    final String shopName;
    final String specialDrink;

    // static variable - shared by all shops
    static String customerCare;

    // static block - runs once when class loads
    static {
        customerCare = "1800-COFFEE";
        System.out.println("Customer care number set to " + customerCare);
    }

    // constructor - assigns final variables
    MainClass(String shopName, String drink) {
        this.shopName = shopName;
        this.specialDrink = drink;
        System.out.println("New CoffeeShop added: " + shopName + " - Special: " + drink);
    }

    // final method - cannot be overridden
    final void showShopDetails() {
        System.out.println("Shop Name: " + shopName);
        System.out.println("Special Drink: " + specialDrink);
        System.out.println("Customer Care: " + customerCare);
    }

    // static method - updates shared info
    static void updateCustomerCare(String newNumber) {
        customerCare = newNumber;
        System.out.println("Customer care updated to: " + customerCare);
    }
}
