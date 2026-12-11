import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Book book1 = new Book("The fellow of the ring", 124);
        Book book2 = new Book("The two tower", 412);
        Book book3 = new Book("The return of the king", 315);

        Book[] books = {book1, book2, book3};
        Library library = new Library("NYC public library", 1999, books);
        library.displayInfo();
    }
}


