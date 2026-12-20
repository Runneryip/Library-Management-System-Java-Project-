package services;
import java.util.ArrayList;
import models.User;
import datamanager.UserList;

public class Login {
	// To conduct a login verification and return a object after successful verification
	public static User loginVerification(String account, String password){
	
		UserList ul = new UserList();
		ArrayList <User> userList = ul.getUserList(); 
		for (User u:userList){
			if ((account.equals(u.getAccount()))&&(password.equals(u.getPassword()))){
				return u;
			}
		}
		return null;
		
	}
}
