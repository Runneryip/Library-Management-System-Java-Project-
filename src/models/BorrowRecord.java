package models;
public class BorrowRecord {

	String recordId;
	String bookName;
	String bookIsbn;
	String memberId;
	String borrowDate;
	String dueDate;
	String returnDate;
	String action;


	public BorrowRecord (String recordId, String bookName, String bookIsbn, String memberId, String borrowDate, String dueDate, String returnDate, String action){

		this.recordId = recordId;
		this.bookName = bookName;
		this.bookIsbn = bookIsbn;
		this.memberId = memberId;
		this.borrowDate = borrowDate;
		this.dueDate = dueDate;
		this.returnDate = returnDate;
		this.action = action;


	}
	
	public String toCSV(){
		return this.recordId + "," + this.bookName + "," + this.bookIsbn + "," + 
		this.memberId + "," + this.borrowDate + "," + this.dueDate + "," + 
		this.returnDate + "," + this.action;
	}


	











}


