package ui;
import models.*;
import services.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

import datamanager.BookDataManager;
import datamanager.BorrowRecordManager;

public class MemberMenu {

	public static void showMemberMenu(Scanner sc, User currentUser){
		
		String borrowRecordPath = "src/Data/BorrowRecord.csv"; 
		String bookPath = "src/Data/BookInf.csv";
		String recordId;
		String bookName;
		String bookISBN;
		String currentUserId; 
		String borrowDate;
		String dueDate;
		String returnDateTime;
		String action;
		boolean isStatusUpdated = false;

		String option;
		while(true){

			try{
				System.out.println ("");
				System.out.println ("====================================================");
				System.out.println ("");
				System.out.println ("                    Memeber Menu                    ");
				System.out.println ("");
				System.out.println ("====================================================");
				System.out.println ("Member: " + currentUser.getUserName());
				System.out.println("1. Borrow book");
				System.out.println("2. Return book");
				System.out.println("3. Exit");
				System.out.print ("Please enter your choice: ");
			
				option = sc.nextLine();

				if (option.equals("1")){
					
					// How to locate the row and change the status?
					// 1. Use the bookInf to locate the row
					// 1. get the data out, and use the data in what i get and change to borrow

					System.out.print ("Please enter book name: ");
					bookName = sc.nextLine();
					System.out.print ("Please enter book ISBN: ");
					bookISBN = sc.nextLine();
					
					// If the book exists, the book status updates firstly.
					if (CSVUtils.isExist (bookPath, bookName) && CSVUtils.isExist (bookPath, bookISBN)){
						Book targetBook = Search.toSearchBook(bookISBN);
						if (targetBook.getStatus().equals("Available")){
							BookDataManager bdm = new BookDataManager();
							isStatusUpdated = bdm.toUpdateBookStatus(bookISBN);
						}else {
							isStatusUpdated =false;
							System.out.println ("Error, this book is borrowed. Please contact our library staff for borrowing.");
						}	
					}else{
						System.out.println("Error, the book does not exist.");
					}
					
					// To insert a borrow record made by this user into Borrow record csv if BookInf successfully updated.
					if (isStatusUpdated){
						LocalDate today = LocalDate.now();
						LocalDate intDueDay = today.plusDays (14);

						recordId = CSVUtils.getNewNo(borrowRecordPath);
						currentUserId = currentUser.getId();
						borrowDate = today.toString();
						dueDate = intDueDay.toString();
						returnDateTime = null;
						action = "Borrow";
						
						BorrowRecord record = new BorrowRecord(recordId, bookName, bookISBN, currentUserId, 
							borrowDate, dueDate, returnDateTime, action);
						
						BorrowRecordManager brm = new BorrowRecordManager();
						brm.toInsertRecord(record);
 
						System.out.println ("====================================================");
						System.out.println ("Borrow Receipt");
						System.out.println ("Borrower: " + currentUser.getUserName());
						System.out.println ("====================================================");
						System.out.println ("Book Name: " + bookName);
						System.out.println ("Book ISBN: " + bookISBN); 
						System.out.println ("Borrow Date: " + borrowDate);
						System.out.println ("Due Date: " + dueDate); 

					}
					


				}else if(option.equals("2")){

					System.out.print("Please enter book name: ");
					bookName = sc.nextLine(); 
					System.out.print("Please enter book ISBN: "); 
					bookISBN = sc.nextLine();

					// Change Book status in BookInf.csv
					if (CSVUtils.isExist(bookPath, bookName) && CSVUtils.isExist(bookPath, bookISBN)){
						Book targetBook = Search.toSearchBook(bookISBN); 
						
						if (targetBook.getStatus().equals("Borrowed")){
							BookDataManager bdm = new BookDataManager();
							isStatusUpdated = bdm.toUpdateBookStatus(bookISBN);
						}else{
							isStatusUpdated = false;
							System.out.println("This book has been return. Please contact our library staff to return your book.");

						}
					}else{
						
						System.out.println("Error, the book does not exist.");
					}

					// To add a record to BorrowedRecord.csv
					if(isStatusUpdated){
						LocalDateTime today = LocalDateTime.now();

						recordId = CSVUtils.getNewNo(borrowRecordPath);
						currentUserId = currentUser.getId();
						borrowDate = null;
						dueDate = null;
						returnDateTime = today.toString(); 
						action = "Return";
						
						BorrowRecord record = new BorrowRecord(recordId, bookName, bookISBN, currentUserId, 
							borrowDate, dueDate, returnDateTime, action);
						
						BorrowRecordManager bdm = new BorrowRecordManager();
						bdm.toInsertRecord(record);
 
						System.out.println ("====================================================");
						System.out.println ("Return Receipt");
						System.out.println("Borrower: " + currentUser.getUserName());
						System.out.println ("====================================================");
						System.out.println ("Book Name: " + bookName);
						System.out.println ("Book ISBN: " + bookISBN); 
						System.out.println ("Borrow Date: " + borrowDate);
						System.out.println ("Return Date: " + returnDateTime);
					}
							
				}else if ( option.equals("3")){
					return;
				}
				else{
					System.out.println("Invalid input, please enter number 1 or 2.");		
			
				}

			}catch (NumberFormatException  e){

				System.out.println("Invalid input, please enter number 1 or 2.");
				
			}

		}
	
	}


}
