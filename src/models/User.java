package models;
public class User{
	private String id; 
	private String role;
	private String account;
	private String password; 
	private String userName;
	private String gender;


	public User (String id,String role, String account, String password, String userName, String gender) {
		this.id = id;
		this.role = role;
		this.account = account; 
		this.password = password; 
		this.userName = userName;
		this.gender = gender;
	}
	
	public String getId(){
		return this.id;
	}

	public String getAccount(){
		return this.account;
	}

	public String getPassword(){
		return this.password;
	}

	public String getUserName(){
		return this.userName; 
	}

	public String getGender(){
		return this.gender;
	}
	public String getRole(){
		return this.role;
	}

}
