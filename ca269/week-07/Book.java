import java.io.*;
import java.lang.*;
import java.util.*;

class Book implements Comparable<Book>{
    String title;
    int pub_year;

    public String getTitle(){
		return title;
    }

    public int getPub_year(){
		return pub_year;
    }

    public int compareTo(Book book) {
        int result = Integer.compare(this.pub_year, book.pub_year);
        if (result == 0){
            return Integer.compare(this.pub_year, book.pub_year);
        }
        else{
            return this.title.compareTo(book.title);
        }
    }
}

class BookByTitle implements Comparator<Book>{
	@Override
	public int compare(Book book1, Book book2){
		return book1.title.compareTo(book2.title);
	}
}

class BookByYear implements Comparator<Book>{
	@Override
	public int comapre(Book book1, Book book2){
		return Integer.compare(book1.pub_year, book2.pub_year);
	}
}
