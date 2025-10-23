package LibraryManagementSystem;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    
    public static void main(String args[]){
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        boolean isAdminLoggedIn = false;
        //Adding Sample Data
        lib.addBook(new Book(1,"Java Programming ","James gosling"));
        lib.addBook(new Book(2,"Effective Java ","Joshua Bloch"));
        lib.addBook(new Book(3,"Clean Code ","Robert C. Martin"));


        lib.addUser(new User(101,"Alice"));
        lib.addUser(new User(102,"Yash"));

        int choice=0;
        do{
            System.out.print("=====================================");
            System.out.println("\n==== Library Management System ====");
            System.out.println("=====================================");
            System.out.println("Enter 1. Show All Books");
            System.out.println("Enter 2. Show All Users");
            System.out.println("Enter 3. Issue Book");
            System.out.println("Enter 4. Return Book");
            System.out.println("Enter 5. Admin Login ");
            System.out.println("Enter 6. Exit");
            System.out.print("Enter Your Choice : ");
           
        try{
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    lib.showAllBooks();
                    break;
                case 2:
                    lib.showAllUsers();
                    break;
                case 3:
                    System.out.print("Enter Book Id: ");
                    int bookId = sc.nextInt();
                    System.out.print("Enter User Id: ");
                    int userId = sc.nextInt();
                    lib.issueBook(bookId, userId);
                    break;
                case 4:
                    System.out.print("Enter Book Id: ");
                    int bId = sc.nextInt();
                    System.out.print("Enter User Id: ");
                    int uId = sc.nextInt();
                    lib.returnBook(bId, uId);
                    break;
                case 5:
                    if(!isAdminLoggedIn){
                        System.out.print("Enter Admin UserName :- ");
                        String username = sc.nextLine();
                        System.out.print("Enter Admin Password : ");
                        String password = sc.nextLine();

                        if(username.equals("admin") && password.equals("1234")){
                            isAdminLoggedIn = true;
                            System.out.println("Admin logged in successfully!");
                            int adminChoice;
                            
                            do{
                                System.out.println("\n---Admin Menu ---");
                                System.out.println("1. Add Book");
                                System.out.println("2. Add User");
                                System.out.println("3. View All Books");
                                System.out.println("4. View All Users");
                                System.out.println("5. Logout");
                                System.out.print("Enter Your Choice: -");
                                adminChoice = sc.nextInt();
                                

                                switch (adminChoice) {
                                    case 1:
                                    
                                        Book lastbook = lib.getLastBook();
                                        int newBookId = lastbook.getId()+1;
                                        sc.nextLine();
                                        System.out.print("Enter Book Title : ");
                                        String title = sc.nextLine();
                                        System.out.print("Enter Author Name: ");
                                        String author = sc.nextLine();
                                        lib.addBook(new Book(newBookId,title,author));
                                        System.out.print("Book Added Successfully!");
                                        break;
                                    case 2:
                                        User lastuser = lib.getLastUser();

                                        int newUserId = lastuser.getId()+1;
                                        sc.nextLine();
                                        System.out.print("Enter User Name: ");
                                        String name = sc.nextLine();
                                        lib.addUser(new User(newUserId, name));
                                        System.out.println("User Added Successfull !");
                                        break;
                                    case 3:
                                         lib.showAllBooks();
                                         break;
                                    case 4:
                                         lib.showAllUsers();
                                         break;
                                    case 5:
                                         System.out.println("Logging out admin...");
                                         isAdminLoggedIn = false;
                                         break;
                               
                                    default:
                                        System.out.println("Invalid Admin Option !");

                                }
                            }while(adminChoice!=5);
                        }else{
                            System.out.println("Invalid Admin credentials !");
                        }
                    }else{
                        System.out.println("Admin Already Logged in !");
                    }
                    break;
                case 6:
                    System.out.println("Exiting System...");
                    break;
                default:
                    System.out.println("invalid choice !");
            }
        }catch(InputMismatchException e){
            System.out.println("Invalid input ! Please enter numeric values only.");
            sc.nextLine();
        }
        }while(choice!=6);
    }
}
