package com.siemens.library.controllers;

import com.siemens.library.models.Book;
import com.siemens.library.models.EBook;
import com.siemens.library.services.BookFactory;
import com.siemens.library.services.Library;

import java.util.List;
import java.util.Scanner;

public class LibraryManager {
    //private static Library library = new Library(); - static class so no need for object

    private static LibraryManager libraryManager;

    //singleton pattern, the constructor is private
    private LibraryManager() {
    }

    //function to return existing instance of LibraryManager
    public static LibraryManager getInstance() {
        //if there is no existing instance, create a new one
        if (libraryManager == null) {
            libraryManager = new LibraryManager();
        }
        return libraryManager; //return instance
    }

    //Operations
    public static void main(String[] args)
    {
        //scanner object
        Scanner s = new Scanner(System.in);
        //variables
        int choice;
        String title;
        String author;
        String isbn;
        int filesize;

        //boolean flag variable for loop
        boolean continueLoop = true;

        System.out.println("Library Management System!\n");
        while(continueLoop)
        {
            //menu
            System.out.println("\nEnter the option number to select an operation:");
            System.out.println("1. Add a book\n2. Add an EBook\n3. Remove a book\n4. Search for a book\n5.List books\n6.Exit");
            System.out.println("\n Enter your choice:");
            choice = s.nextInt();

            switch(choice)
            {
                case(1):
                {
                    //getting book details
                    System.out.println("\nEnter book details (Title, Author, ISBN): ");
                    title = s.next();
                    author = s.next();
                    isbn = s.next();

                    //creating book
                    Book newBook = BookFactory.createBook(title, author, isbn);

                    //adding book
                    Library.addBook(newBook);
                    break;
                }
                case(2):
                {
                    System.out.println("\nEnter book details (Title, Author, ISBN, fileSize): ");
                    title = s.next();
                    author = s.next();
                    isbn = s.next();
                    filesize = s.nextInt();

                    Book newBook = BookFactory.createBook(title, author, isbn, filesize);
                    Library.addBook(newBook);
                    break;
                }
                case(3):
                {
                    System.out.println("\nEnter isbn of book to be removed:");
                    isbn = s.next();
                    Library.removeBook(isbn);
                    break;
                }
                case(4):
                {
                    System.out.println("\nEnter book title to search for:");
                    title = s.next();
                    Book foundBook = Library.findBook(title);
                    if( foundBook!= null)
                        System.out.println("Book found!\n"+foundBook.toString());
                    break;
                }
                case(5):
                {
                    List<Book> bookList = Library.getAllBooks();
                    System.out.println("\nAll books in library:");
                    for(Book book: bookList)
                        System.out.println(book.toString());
                    System.out.println();
                    break;
                }
                case(6):
                {
                    continueLoop = false;
                    System.out.println("Bye!");
                    break;
                }
                default:
                {
                    System.out.println("Not a valid choice");
                }
            }
        }
    }
}
