
//Object Passing as Parameter
//LAB 11 : 3. Write a Java program to create a Book class with title and author. Pass the object to a method and print book details.

class BookLab11 {
    String title;
    String author;

    BookLab11(String title, String author) {
        this.title = title;
        this.author = author;
    }

    static void printBookDetails(BookLab11 b) {
        System.out.println("----- Library Log -----");
        System.out.println("Title  : " + b.title);
        System.out.println("Author : " + b.author);
    }

    public static void main(String[] args) {
        BookLab11 myBook = new BookLab11("Java Programming", "Herbert Schildt");
        
        // Passing the object 'myBook'
        printBookDetails(myBook);
    }
}