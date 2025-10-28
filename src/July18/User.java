package July18;

// Parent class
public class User {
    void login() {
        System.out.println("Parent user logs in");
    }
}

// Child class that overrides login()
class Admin extends User {
    @Override
    void login() {
        System.out.println("Admin logs in with full access");
    }
}

// Another child class that overrides login()
class Guest extends User {
    @Override
    void login() {
        System.out.println("Guest logs in with limited access");
    }
}
