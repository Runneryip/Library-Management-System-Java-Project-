package ui;
import java.util.Scanner;
import models.User;
import services.Login;

public class LoginUI {

    	public static void showLoginUI(Scanner sc){
            String account;
            String password;
            User currentUser;

            while (true){
                System.out.println ("");
                System.out.println ("====================================================");
                System.out.println ("=====================Login Page=====================");
                System.out.println ("====================================================");
		        System.out.println ("");
                System.out.println ("Sample Account: admin (Admin)");
                System.out.println ("                chantaiman (Member 1)");
                System.out.println ("Sample password: admin (Admin)");
                System.out.println ("                123456 (Member 1)");
                System.out.println ("");
                System.out.println ("====================================================");
                System.out.println ("====================================================");
                System.out.print("Please enter your account: "); 
                account = sc.nextLine();
                System.out.print("Please enter your password: "); 
                password = sc.nextLine();

                currentUser = Login.loginVerification(account, password);
				// To check whether the role is 
                if (currentUser != null){
                    if (currentUser.getRole().equals ("Admin")){
                        AdminMenu.showAdminMenu(sc,currentUser);
                        return;
                    }else {
                        MemberMenu.showMemberMenu(sc,currentUser);
                        return;
                    }
                    
                }else {
                    System.out.println("Wrong account or password!");
                    return;
                }
            }       
        }                      
	
}
