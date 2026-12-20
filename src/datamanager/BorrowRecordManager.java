package datamanager;
import models.*;
import java.util.ArrayList;
import java.io.*;

public class BorrowRecordManager{

	String borrowRecordPath = "src/Data/BorrowRecord.csv";
	ArrayList <BorrowRecord> borrowRecords = new ArrayList<BorrowRecord>();

	// Constructor used to initialize borrowRecords ArrayList
	public BorrowRecordManager(){
		String line;
		try{
			BufferedReader br = new BufferedReader (new FileReader(this.borrowRecordPath));
			while ((line = br.readLine())!= null){
				String [] data = line.split(",");
				BorrowRecord record = new BorrowRecord (data[0], data[1], data[2], data[3], data [4], data[5], data[6], data[7]);

				borrowRecords.add (record);
			}
			br.close();
		}catch(Exception e){
			e.printStackTrace();
		}


	} 

	// To insert a row to BorrowRecord.csv
	public boolean toInsertRecord (BorrowRecord inputRecord){
		
		borrowRecords.add(inputRecord);
		
		try{
			BufferedWriter bw = new BufferedWriter(new FileWriter (borrowRecordPath));
			for (BorrowRecord record:borrowRecords){
				bw.write(record.toCSV());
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

