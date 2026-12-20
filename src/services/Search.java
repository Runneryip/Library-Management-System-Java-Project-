package services;
import java.util.ArrayList;
import models.Book;
import datamanager.BookDataManager;

public class Search {

	// To search a book using entered data (Book name or ISBN)
	public static Book toSearchBook(String bookInf){
	
		BookDataManager bdm = new BookDataManager(); 

		ArrayList<Book> bookList = bdm.toGetRows(); 

		for (Book b: bookList){

			if (b.getBookName().equals(bookInf)){
				return b;
			
			}else if (b.getBookISBN().equals(bookInf)){
				return b;
			}
		}
		return null;
			

	}	
}
