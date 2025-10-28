package July21;

//Superclass
class Book {
    String name;    // Instance variable for the book's title
    String author;   // Instance variable for the book's author
    int yearOfPublic; // Instance variable for the publication year

    // Constructor 1: Initializes title and author
    // 1. 'this' to differentiate instance variable from parameter
    Book(String name, String author, int publicationYear) { // Param constructor
        this.name = name;      // 'this.title' refers to the instance variable
        this.author = author;    // 'this.author' refers to the instance variable
        this.yearOfPublic = publicationYear; // 'this.yearOfPublic' refers to the instance variable

        System.out.println("Book written : " + this.name + " by " + this.author);
    }

    // Method to display book details
    void displayBook() {
        System.out.println("Title: " + this.name + ", Author: " + this.author + ", Year: " + this.yearOfPublic);
    }
}