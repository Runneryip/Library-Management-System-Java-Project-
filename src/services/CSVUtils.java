package services;

import java.io.BufferedReader;
import java.io.FileReader;

public class CSVUtils {
	
	// To generate a String type number by adding 1 on the number obtained from 
	// the first column (ID/No) of a CSV file
    public static String getNewNo (String path){
		
		String number;
		String line;
		String lastLine = null;

		try{

			FileReader fl = new FileReader(path);
			BufferedReader br = new BufferedReader (fl); 
			br.readLine();

			if ((line = br.readLine()) == null || line.isBlank()){
				br.close();
				return "1";
			}else {
				lastLine = line;
			}

			while ((line = br.readLine())!=null){
				lastLine = line;
			}
			
			br.close();
			String[] lastData = lastLine.split(",");
			number = Integer.toString ((Integer.parseInt(lastData[0]) + 1));
			return number;
		}catch(Exception e){
			e.printStackTrace();
			
		}
		return "Error";

	}
	
	// To check whether the entered data (Book name or Book ISBN) exist in a csv file
    public static boolean isExist (String path, String inputValue){
		String row;
		try{
			FileReader fl = new FileReader(path); 
			BufferedReader br = new BufferedReader(fl); 

			br.readLine();
			
			while ((row = br.readLine())!= null){
				
				String[] data = row.split(","); 

				for (int i = 1; i<data.length; i++){

					if (inputValue.equals(data[i])){
						br.close();
						return true;
					}

				}
			
			}
			br.close();
			return false;


		}catch(Exception e){

			e.printStackTrace();
		}

		return false;

    }
}