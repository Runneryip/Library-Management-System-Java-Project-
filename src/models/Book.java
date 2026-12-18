package models;

public class Book {

	private String bookNo; 
	private String bookName; 
	private String bookISBN; 
	private String status;


	public Book (String bookNo, String bookName, String bookISBN, String status){
	
		this.bookNo = bookNo; 
		this.bookName = bookName; 
		this.bookISBN = bookISBN; 
		this.status = status;

	}

	public String getBookNo(){
		return this.bookNo;
	}

	public String getBookName(){

		return this.bookName;

	}

	public String getBookISBN(){
		
		return this.bookISBN;
	}

	public String getStatus(){
		return this.status;
	}

	public void setStatus(String status){

		this.status = status;

	}

	public String toString (){

		return "Book ID: " + this.bookNo + "\n" + "Book Name: " + this.bookName + "\n" + "Book ISBN: " + this.bookISBN + "\n" + "Book Status: " + this.status; 

	}
	public String toCSV(){

		return bookNo + "," + bookName + "," + bookISBN + "," + status;
	}
}
