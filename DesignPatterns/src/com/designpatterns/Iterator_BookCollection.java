package com.designpatterns;

import java.util.ArrayList;
import java.util.List;

class Book {
    private String title;

    public Book(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

interface Iterator<T> {
    boolean hasNext();
    T next();
}

class BookIterator implements Iterator<Book> {
    private List<Book> books;
    private int position = 0;

public BookIterator(List<Book> books) {
        this.books = books;
    }
    @Override
    public boolean hasNext() {
        return position < books.size();
    }
    @Override
    public Book next() {
        return books.get(position++);
    }
}

interface BookCollection {
    Iterator<Book> createIterator();
}

class Library implements BookCollection {
    private List<Book> books = new ArrayList<>();

public void addBook(Book book) {
        books.add(book);
    }
    @Override
    public Iterator<Book> createIterator() {
        return new BookIterator(books);
    }
}

public class Iterator_BookCollection {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new Book("Design Patterns"));
        library.addBook(new Book("Clean Code"));
        library.addBook(new Book("Effective Java"));
        
        Iterator<Book> iterator = library.createIterator();
        
        System.out.println("Books in the library:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next().getTitle());
        }
    }
}

