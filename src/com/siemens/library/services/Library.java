package com.siemens.library.services;

import com.siemens.library.models.Book;
import com.siemens.library.models.EBook;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Library {
    //list of library books
    private static List<Book> libraryBooks = new ArrayList<>();

    //creating library books
    static{
        libraryBooks.add(new Book("Title1", "Author1", "1", true));
        libraryBooks.add(new Book("Title2", "Author2", "2", false));
        libraryBooks.add(new Book("Title3", "Author3", "3", true));
        libraryBooks.add(new EBook("Title4", "Author1","5", 34, true));
    }

    public static void addBook(Book book)
    {
        for(Book b: libraryBooks)
        {
            if(b.equals(book))
            {
                System.out.println("Book already in library!");
                return;
            }
        }
        libraryBooks.add(book);
        System.out.println("Book added to library!\n");
    }

    public static void removeBook(String isbn)
    {
        //remove book if it exists
        boolean removedBook = libraryBooks.removeIf(book -> Objects.equals(book.getIsbn(), isbn));
        if(removedBook) //if true, an object was removed
            System.out.println("Book " +isbn +" removed from library!\n");
        else //if no object was removed
            System.out.println("Book with isbn: "+isbn+" not found\n");
    }

    public static Book findBook(String title)
    {
        //search for library book with same title
        for(Book book: libraryBooks)
        {
            if(Objects.equals(book.getTitle(), title))
                return book; //return book if found
        }
        return null;
    }

    public static List<Book> getAllBooks() {
        return libraryBooks; //return list of books
    }

    //just for testing - printing all library books
    public static void printAllBooks()
    {
        System.out.println("\nPrinting all books:");
        for(Book book: libraryBooks)
            System.out.println(book.toString());
        System.out.println();
    }

    public static void main(String[] args)
    {
        //original library list
        printAllBooks();

        //adding a book
        Book book1 = new Book("Math", "Author1", "43", true);
        addBook(book1);
        printAllBooks();

        //adding an ebook
        System.out.println("\nAdding an Ebook:");
        Book book2 = new EBook("Math", "Author1", "27",456, true);
        addBook(book2);
        printAllBooks();

        //finding a book
        Book foundbook =  findBook("Math");
        if(foundbook != null)
            System.out.println("Book found: "+foundbook.toString() +"\n");
        else
            System.out.println("No book with matching title found!\n");

        //retrieving all books
        System.out.println("\nGet All Books:");
        List<Book> bookList = getAllBooks();
        for(Book book: bookList)
            System.out.println(book.toString());

        //removing a book
        System.out.println("\nRemoving book: ");
        removeBook("4");
        printAllBooks(); //checking changes
    }
}
