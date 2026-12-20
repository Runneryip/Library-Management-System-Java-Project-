package datamanager;
import models.User;
import java.util.ArrayList;
import java.io.*;

public class UserList{
	
	// To create a ArrayList to store all the data from CSV when the user call the function getUserList(); 
	ArrayList <User> userList = new ArrayList <User> (); 
	String userPath = "src/Data/UserInf.csv"; 

	// Constructor used to initialize the userList
	public UserList (){
		
		try {
			FileReader fl = new FileReader (userPath); 
			BufferedReader br = new BufferedReader (fl); 

			String row;

			while ((row = br.readLine()) != null){
				
				String [] data = row.split(",");
				User user = new User (data[0], data[1], data[2], data[3], data[4], data[4]); 
				userList.add (user); 	
				
			}

			br.close();


		}catch (Exception e) {
			e.printStackTrace();
		}
		

	}
	
	// Return whole ArrayList for login
	public ArrayList<User> getUserList(){

		return userList;

	}

}
