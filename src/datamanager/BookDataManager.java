package datamanager;
import models.Book;
import java.util.ArrayList;
import java.io.*; 


public class BookDataManager{
	ArrayList <Book> bookList = new ArrayList <Book>(); 
	String bookPath = "src/Data/BookInf.csv";
	// Constructor to create BookList
	public BookDataManager (){

		try {
			String aRow;
			FileReader fl = new FileReader (this.bookPath); 
			BufferedReader br = new BufferedReader(fl);

			while ((aRow = br.readLine())!=null){

				String[] data = aRow.split(",");
				Book book = new Book(data[0], data[1], data[2], data[3]); 			
				bookList.add (book);
			}
			br.close(); 		
			
		}catch (Exception e) {
			e.printStackTrace(); 
		}
		
	}

	// To insert a row to BookList and update the BookInf.CSV
	public void toInserRow (Book row){
	
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter (this.bookPath));
			bookList.add(row);

			for (Book b:bookList){
				bw.write(b.toCSV());
				bw.newLine();

			} 
			bw.close();
		}catch(Exception e){
			e.printStackTrace();
		}

	}
	// To delete a row by bobokID inputed by user, and update the BookInf.csv
	public void toDeleteRow (Book book){

		//InputValue = BooKId;(getBookNo)
		bookList.removeIf(b -> b.getBookNo().equals(book.getBookNo()));		
		try {
			
			BufferedWriter bw = new BufferedWriter(new FileWriter (bookPath));

			for (Book b:bookList){
				bw.write(b.toCSV());
				bw.newLine();
			}
			bw.close();
		}catch (Exception e){
			e.printStackTrace();
		}
	}

	// To return a BookList for display whole table
	public ArrayList<Book> toGetRows(){
		return bookList;
	}
	
	// To change the book Status
	public boolean toUpdateBookStatus(String inputValue){

		for (int i = 1; i < bookList.size(); i++){			
			Book b = bookList.get(i);
			if (inputValue.equals (b.getBookName()) || inputValue.equals(b.getBookISBN())){
				if (b.getStatus().equals("Available")){
					b.setStatus("Borrowed");
				}else{
					b.setStatus("Available");
				}
			}
		}

		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(bookPath));
			for (Book b:bookList){
				bw.write(b.toCSV());
				bw.newLine();
			}
			bw.close();
			return true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return false;
	}
}
