package July21;

// Ebook.java - Subclass extending Book
class Ebook extends Book {
    String genre; // New instance variable specific to Ebook
    int size; // New instance variable for file size (renamed from 'fileSizeMB')

    // Constructor 1: Ebook with full details
    // 3. 'super()' to invoke superclass constructor
    Ebook(String name, String author, int yearOfPublic, String genre, int size) {
        // Calls the Book(name, author, yearOfPublic) constructor
        super(name, author, yearOfPublic); // 'super()' must be the first statement
        this.genre = genre; // 'this.genre' refers to Ebook's instance variable
        this.size = size; // 'this.size' refers to Ebook's instance variable
        System.out.println("Ebook created with genre: " + this.genre);
    }

    // Constructor 2: Ebook with default genre and size
    // 2. 'this()' to invoke another constructor in the same class (constructor chaining)
    Ebook(String name, String author, int yearOfPublic) {
        // Calls the first Ebook constructor (Ebook(name, author, yearOfPublic, genre, size))
        this(name, author, yearOfPublic, "Fiction", 5); // Default genre "Fiction", size 5MB
        System.out.println("Ebook created with default genre and 5MB size.");
    }

    // Overriding superclass method
    // 2. 'super.method()' to invoke superclass method
    @Override
    void displayBook() { // Corrected method name to match superclass
        super.displayBook(); // Calls the displayBook() method from the Book superclass
        System.out.println("Genre: " + this.genre + ", Size: " + this.size); // Corrected variable names
    }

    // Example of a shadowed variable (less common, but shows usage)
    String author = "Mystery Specialist"; // This 'author' shadows the 'author' from Book

    public void showAuthor() {
        System.out.println("Ebook's specific author (shadowed): " + this.author); // Refers to Ebook's 'author'
        System.out.println("Book's general author: " + super.author); // Refers to Book's 'author'
    }

    // 3. 'this' to pass the current object as an argument
    // This method demonstrates passing the current Ebook object ('this') as an argument to another method
    // within the same class (or a related class, without needing a separate "helper" class).
    public void shareWithFriend(Ebook friendEbook) {
        System.out.println(this.name + " (by " + this.author + ") is sharing itself with " + friendEbook.name + ".");
        friendEbook.receiveSharedEbook(this); // 'friendEbook' receives 'this' (the current Ebook)
    }

    // A method to receive a shared Ebook from another Ebook
    public void receiveSharedEbook(Ebook sharedEbook) {
        System.out.println(this.name + " received shared Ebook: " + sharedEbook.name + ".");
    }
}