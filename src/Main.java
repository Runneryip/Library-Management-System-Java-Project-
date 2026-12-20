import java.util.*;
import ui.BookSearchUI;
import ui.LoginUI;

public class Main {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		String option;
		while(true){
			try {
				System.out.println ("");
				System.out.println ("====================================================");
				System.out.println ("");
				System.out.println ("     Welcome to HKMU Library Management System      "); 
				System.out.println ("");
				System.out.println ("====================================================");
				System.out.println ("1. Login");
				System.out.println ("2. Book Search"); 
				System.out.println ("3. Exit");
				System.out.print("Please enter your choice: "); 
				option = sc.nextLine();
				System.out.println("");

				if (option.equals("1") ){
					LoginUI.showLoginUI(sc);
				}else if (option.equals("2")){
					BookSearchUI.bookSearch(sc);
				}else if (option.equals("3")){
					return;	
				}else{
					System.out.println("Invalid input, please enter again.");
				}
			}
			catch (NumberFormatException e){
				System.out.println ("Invalid input, please enter again.");
			}

		}
	
	}
}
