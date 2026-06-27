class BookLab3 {

    String title;
    int pages;

    void displayBook() {
        System.out.println("Book Title: " + title);
        System.out.println("Pages: " + pages);
    }

    public static void main(String[] args) {

        BookLab3 b1 = new BookLab3();
        BookLab3 b2 = new BookLab3();
        BookLab3 b3 = new BookLab3();

        b1.title = "Java Basics";
        b1.pages = 300;

        b2.title = "Python Guide";
        b2.pages = 250;

        b3.title = "Data Structures";
        b3.pages = 400;

        b1.displayBook();
        b2.displayBook();
        b3.displayBook();
    }
}