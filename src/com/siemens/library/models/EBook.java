package com.siemens.library.models;

public class EBook extends Book {

    private int fileSize;

    public EBook(String title, String author, String isbn, int size,  boolean available) {
        super(title, author, isbn, available); //calling parent class constructor
        this.fileSize = size; //setting size in same object
    }

    //getter
    public int getFileSize() {
        return fileSize;
    }

    //setter
    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    @Override
    public String toString() {
        return "com.siemens.library.models.EBook{" +
                "title='" + this.getTitle() + '\'' +
                ", author='" + this.getAuthor() + '\'' +
                ", isbn='" + this.getIsbn() + '\'' +
                ", fileSize=" + fileSize + '\''+
                ", available=" + this.isAvailable() +
                '}';
    }
}
