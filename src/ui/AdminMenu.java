package ui;
import services.*;
import models.Book;
import models.User;
import java.util.ArrayList;
import java.util.Scanner;

import datamanager.BookDataManager;

public class AdminMenu {

	public static void showAdminMenu(Scanner sc, User currentUser){
		String bookPath = "src/Data/BookInf.csv"; 
		String bookInf;
		String bookName;
		String bookISBN;
		String bookId;
		String option;


		while(true){

			try{
				System.out.println("");
				System.out.println("====================================================");
				System.out.println("");
				System.out.println("                    Admin Menu                      ");
				System.out.println("");
				System.out.println("====================================================");
				System.out.println(""); 
				System.out.println("           *** Welcome Administrator ***            "); 
				System.out.println("");
				System.out.println("===================================================="); 
				System.out.println("1. Add Book");
				System.out.println("2. Remove Book");
				System.out.println("3. Search Book");
				System.out.println("4. Update Book Status");
				System.out.println("5. List All Books");
				System.out.println("6. Exit");
				System.out.print ("Please enter your choice: ");
				option = sc.nextLine();
				
				// Add book
				if (option.equals("1")){
					System.out.print ("Please enter book name: ");
					bookName = sc.nextLine();
					System.out.print ("Please enter book ISBN: ");
					bookISBN = sc.nextLine();
					if (CSVUtils.isExist(bookPath, bookISBN)){
						System.out.println("Error, this book exist.");
					}else {
						bookId = CSVUtils.getNewNo(bookPath); 
						Book book = new Book (bookId,bookName,bookISBN,"Available");
						BookDataManager bdm = new BookDataManager(); 
						bdm.toInserRow(book);
						System.out.println ("Successfully inserted!"); 
					}
				// Remove a book
				}else if(option.equals("2")){
					System.out.print ("Please enter book name or ISBN: ");
					bookInf = sc.nextLine();
					if (CSVUtils.isExist(bookPath, bookInf)){
						
						Book targetBook = Search.toSearchBook(bookInf);
						System.out.println (targetBook.toString());
						System.out.print ("The details of row to be deleted listed, enter " + "\"" + "y" + "\"" + " to confirm to delete, and enter " + "\"" + "n" + "\"" + " to exit. Please enter your choice: ");
						option = sc.nextLine();
						if (option.equals ("y")){
							BookDataManager bdm = new BookDataManager();
							bdm.toDeleteRow(targetBook);
							System.out.println("Successfully deleted!");
						}
					}else {
						System.out.println ("Error, " + bookInf + " does not exist.");
					}
				// To search book using user input value by Search.toSearchBook().
				}else if (option.equals("3")) {

					System.out.print("Please enter book name or ISBN: ");
					bookInf = sc.nextLine ();
					Book currentBook =Search.toSearchBook(bookInf);
					System.out.println(currentBook.toString());

				// To update the book status
				}else if(option.equals("4")){

					System.out.print("Please enter book name or ISBN: ");
					bookInf = sc.nextLine();
					Book targetBook = Search.toSearchBook(bookInf);

					if (targetBook == null){
						System.out.println("Error, " + bookInf + " does not exist.");
					}else{
						System.out.println (targetBook.toString());
						System.out.print ("The status of book to be changed listed, enter " + "\"" + "y" +"\"" + " to confirm to change, and enter " + "\"" + "n" + "\"" + " to exit. Please enter your choice: ");
						option = sc.nextLine();
						BookDataManager bdm = new BookDataManager();
						bdm.toUpdateBookStatus(bookInf);
						System.out.println("Successfully updated.");
						}
					}else if (option.equals("5")){
					
					BookDataManager bdm = new BookDataManager();
	
					ArrayList <Book> bookList = bdm.toGetRows();
					
					String firstRow = bookList.get(0).toCSV();
					
					String [] data = firstRow.split(",");
					
					System.out.println("");

					System.out.printf ("%-10s %-25s %-18s %-12s%n", data[0], data[1], data[2], data[3]);

					System.out.println("-----------------------------------------------------------------------");
					
					

					for (int i = 1; i < bookList.size(); i++){

						String line = bookList.get(i).toCSV();

						data = line.split(",");
						
						System.out.printf("%-10s %-25s %-18s %-12s%n", data[0], data[1], data[2], data[3]);
						
					}
				}else if (option.equals ("6")) {
					return;
				}else{
					System.out.println("Please enter valid number.");
				}
									
			}catch (NumberFormatException  e){

				System.out.println("Invalid input, please enter again.");
				
			}

		}
	}
	

}
