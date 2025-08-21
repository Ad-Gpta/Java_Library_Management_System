package com.siemens.library.services;

import com.siemens.library.models.Book;
import com.siemens.library.models.EBook;

public class BookFactory {

    //method for creating Book
    public static Book createBook(String title, String author, String isbn)
    {
        return new Book(title, author, isbn, true);
    }

    //overloaded method for creating Ebook
    public static Book createBook(String title, String author, String isbn, int fileSize)
    {
        //Book newBook = new EBook(title, author, isbn, fileSize, true);
        return new EBook(title, author, isbn, fileSize, true);
    }
}
