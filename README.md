# Structure
1. System look like:
    1. Login with normal account
        1. Enter account
        1. Enter password
        1. Login Successful
            1. Two options show
                1. Borrow Book
                2. Return Book
    1. Book Search
        1. Result return    
    1. Login with administrative account
        1. To add a new record of a book to BookInf table 
        1. To remove a record of a book in BookInf table
        1. To search a book with book name or book IBSN

1. Entry point
    1. Option 1 -> Login 
        1. To show user infromation **[X]**
        1. To distinguish the role of login-user
        1. To show two options based on the role
            1. Normal User Mode
                1. Borrow book
                1. Return book
            1. Administrative Mode
                1. Add book
                1. Remove book
                1. Search book
                1. List all book in list format
                1. Update the book status (Available || Borrowed)
    1. Option 2 --> Book Searching **[X]**


# Function built in Main.java
1. Login
```login()```
1. Memeber Menu 
```public static void memberMenu(){...}```
1. Admin Menu
```public static void adminMenu(){...}```
1. Book Search
```public static void bookSearch(){...}```
1. rowNo generation
```public static String getNewNo(String path){...}```
    1. To pass a path (Your csv file) and return a row number for a row addition.
    1. Row number = LastRowNo + 1
1. Insert row
```public static void toInsertRow(String path, String row){...}```
    1. To pass the path and row to function
    1. Row inserted
    1. Row formart: "x,y,z\n"
1. checking for value exists in a table 
```public static boolean isExist (String path, String inputValue){...}```
1. Book Status update
```public static boolen toUpdateBookStatus (String mode, String path, String inputValue){...}```
1. Row removal 
```public static void toDeleteRow(String path, String inputValue){...}```
1. To get all rows in table for display all data.
```toGetRows(String path){...}```
# Module
## Normal User module
1. Login Module & Login flow **[X]**
    1. **User Information Retrieval** **[X]**
        1. User class **(User.java)**
            1. A class for user object creation
        1. UserList **(UserList.java)**
            1. An ArrayList <User> is created to store the obejcts created by using a row of data from UserInf.csv.
            1. A method created in to use the data from CSV to create object and sotre it into a ArrayList created in same class.
    1. **Login verification** ***(Login.java)***
        **To use the account and password collected from the entry point to verify whether the collected account and password matchs the data in the CSV files. **
        1.  A static method ```loginVerification(String account, String password)``` created to conduct verification and return a User object to **Main.java** for UserInf display.
    1. **Role Verification** 
        1. To check the role
    1. Action flow:
        1. User enter account and password in terminal
        1. ```Login.loginVerification(String account, String password)``` called to match the inputed data to the data in CSV file.
            1. ```public ArrayList<User> getUserList(){}``` located **User.java**
        1. If matched, ```Login.loginVerificaion (String account, String password)``` retrun a object called currentUser.
        1. Use the current user to get the name and gender for display
1. Book Seaching System **[X]**
    1. Book object creation **(Book.java)**
    1. ArrayList <Book> created for storing the book object **BookList.java**
    1. Book Search **Search.java**
        1. Get name or IBSN from entrypoint ->```toSearchBook(String bookInf)```
        1. Compare to object
        1. Return object
        1. Use object in Main.java
1. Borrow & Return Book System **[X]**
    1. Related methods: 
        1. ```public static void memberMenu(){...}```
        1. ```public static String getNewNo(String path){...}```
        1. ```public static void toInsertRow(String path, String row){...}```
        1. ```public static boolean isExist (String path, String inputValue){...}```
        1. ```public static boolen toUpdateBookStatus (String mode, String path, String inputValue){...}```
    1. Action flow
        1. login() -> memberMenu display
        1. Borrow
            1. User enters book name and IBSN
            1. Use ``` isExist()``` to check whether the book exist or not
            1. Book exists -> book status update by ```toUpdateBookStatus()```, and return boolean value for record the 
            1. To use ```getNewNo()``` to get a row id for BorrowRecord.csv
            1. To insert a record to BorrowRecord.csv by ```toInsertRow()```

##Admin User Module 
1. Add Book System **[X]**
1. Remove Book System **[x]**
1. Search Book System **[X]**
1. Update Book Status **[X]**
1. List all Books **[X]**
1. Exit **[X]**

1. Book Searching System
    1. Ask user to input the Book Name or IBSN (A serial number for publised book)
    1. Existing or Not Existing
        1. Existing -->Return book information
            1. Book name
            1. Book IBSN
            1. Status (Borrowed or Be available)
        1. Book not existing --> Return "Opps, our library does not currently have this book in its collection."
1. Borrow Book System
    1. Ask user to enter the book IBSN and enter 
    1. To verify whether we have this book and the availability of this book
        1. Be available --> return successful borrow information
            1. Book Name 
            1. Book IBSN
            1. Return date (10 days after borrowing)
        1. Not available
            1. Error message display: "Opps, this book is not available now!"
1. Book Returning System
    1. Ask user to input the Book IBSN and to verify whether this book is borrowed by this user. 
        1. Successful verification --> Book status updata, borrow record in user account removed
        1. Verification fails --> Return error message: "Opps, you did not borrow this book!"
1. CSV Structure
    1. Book information
        1. bookNO, bookName, bookIBSN, status
    1. Account
        1. userNo, account, password, userName, gender
    1. Borrow record
    1. borrowNo, bookNname, bookIBSN, borrowerNo(UserNo), returnDate

#Code Arrangement
1. UI file 
    1. memberMenu.java **[X]**
    1. adminMenu.java **[X]**
    1. LoginMenu.java **[X]**
    1. SearchMenu.java **[X]**
1. Data management
    1. UserDataManager.java **[X]**
    1. BookDataManager.java **[X]**
    1. BorrowRecordManager.java **[X]**
1. Services
    1. CSVUtils.java **[X]**
    1. Login.java **[X]**
1. models
    1. User.java **[X]**
    1. Book.java **[X]**
    1. BookRecord.java **[X]**
1. DataManager
    1. UserDataManager.csv **[X]**
    1. BookDataManager.csv **[X]**
    1. BorrowRecordManager.csv **[X]**
    
