package ui;
import models.Book;
import java.util.Scanner;

import services.Search;

public class BookSearchUI {
    public static void bookSearch(Scanner sc){
		String bookInf;
		Book currentBook;

		System.out.print ("Please enter a book name or book ISBN for searching: ");
		bookInf = sc.nextLine();
		currentBook = Search.toSearchBook(bookInf);
		if (currentBook != null){

			System.out.println(currentBook.toString());

		}else{

			System.out.println(bookInf + " is not in collection.");
			System.out.println ("");
					
		}
		

	}
}
