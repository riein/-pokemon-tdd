package librarySystem;

import java.util.ArrayList;
import java.util.List;

public class Library {

    public static void main(String[] args) {
        Library library = new Library();

        library.addBook("El Quijote");
        library.addBook("1984");

        System.out.println(library.getBooks());

        library.removeBook("1984");

        System.out.println(library.getBooks());
    }

    private List<String> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(String title) {
        books.add(title);
    }

    public void removeBook(String title) {
        books.remove(title);
    }

    public List<String> getBooks() {
        return books;
    }
}