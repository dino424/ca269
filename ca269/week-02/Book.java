import java.util.Scanner;
import java.util.Arrays;

enum BookMedium {
	PhysicalBook, EBook, AudioBook
}
enum BookGenre {
	Fiction, NonFiction
}
enum BookRating {
	Rating1(1),
	Rating2(2),
	Rating3(3),
	Rating4(4),
	Rating5(5);

	public final int rating;
	BookRating(int rating) {this.rating = rating;}

	public String toString() {
		return "Rating" + this.rating;
	}
}


class Book{
	private String title = "";
	private String author = "";
	private BookMedium medium;
	private BookGenre genre;
	private BookRating rating;
	private int p_year = 0;
	private int fin_year = 0;

	public Book(String title, String author, BookGenre genre){
		this.title = title;
		this.author = author;
		this.genre = genre;
	}
	public Book(String title, String author, BookGenre genre, int p_year){
		this.title = title;
		this.author = author;
		this.p_year = p_year;
		this.genre = genre;
	}
	public Book(String title, String author, BookGenre genre, int p_year, int fin_year, BookMedium medium, BookRating rating){
		this.title = title;
		this.author = author;
		this.p_year = p_year;
		this.fin_year = fin_year;
		this.medium = medium;
		this.genre = genre;
		this.rating = rating;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public int getPublishedDate() {
		return p_year;
	}

	public int getReadDate() {
		return fin_year;
	}

	public BookGenre getGenre() {
		return genre;
	}

	public BookMedium getMedium() {
		return medium;
	}

	public BookRating getRating() {
		return rating;
	}

	public String toString() {
		StringBuilder result = new StringBuilder(this.title + " by " + this.author);
		if (p_year != 0){
			result.append(" (").append(p_year).append(")");
		}
		if (fin_year != 0){
			result.append(" - read in ").append(fin_year).append(", rated ").append(rating.rating).append("/5");
		}
		return result.toString();
	}

    public static void main(String[] args) {
        Book b1 = new Book("Children of Time", "Adrian Tchaikovsky", BookGenre.Fiction);
        System.out.println(b1);
        Book b2 = new Book("The Fifth Season", "N. K. Jemesin", BookGenre.Fiction, 2015);
        System.out.println(b2);
        Book b3 = new Book("Perdido Street Station", "China Mieville",
            BookGenre.Fiction, 2000, 2020, BookMedium.EBook, BookRating.Rating5);
        System.out.println(b3);

        System.out.println(b1.getTitle());
        System.out.println(b1.getAuthor());
        System.out.println(b1.getGenre());
        System.out.println(b2.getPublishedDate());
        System.out.println(b3.getReadDate());
        System.out.println(b3.getMedium());
        System.out.println(b3.getRating());

    }
}
