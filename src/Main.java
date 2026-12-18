import java.util.*;
import ui.BookSearchUI;
import ui.LoginUI;

public class Main {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		int option;
		while(true){
			try {
				System.out.println ("====================================================");
				System.out.println ("");
				System.out.println ("Welcome to HKMU Libary Management System"); 
				System.out.println ("");
				System.out.println ("====================================================");
				System.out.println ("1. Login");
				System.out.println ("2. Book Search"); 
				System.out.print("Please enter your choice: "); 
				option = Integer.parseInt(sc.nextLine());

				if (option == 1){
					LoginUI.showLoginUI(sc);
				}else if (option == 2){
					BookSearchUI.bookSearch(sc);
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
