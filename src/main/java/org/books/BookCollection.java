package org.books;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookCollection {
    private final List<String> books;

    public BookCollection() {
        this.books = new ArrayList<>();
    }

    public List<String> getBooks() {
        return this.books;
    }

    public void addBook(String name) {
        if (!books.contains(name)) {
            this.books.add(name);
        }
    }

    public String getBookAt(int position){
        return books.get(position);
    }

    public void addBookAt(int position, String name){
        if (!books.contains(name)) {
            this.books.add(position, name);
        }
    }

    public void deleteBook(String name){
        if(books.contains(name)){
            this.books.remove(name);
        }
    }

    public List<String> getSortedBooks(){
        List<String> sorted = new ArrayList<>(books);
        Collections.sort(sorted);
        return sorted;
    }
}
