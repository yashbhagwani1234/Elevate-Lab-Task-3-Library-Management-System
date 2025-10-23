package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class Library {
    List<Book> books;
    List<User> users;
    Library(){
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book){
        books.add(book);
    }

    public void addUser(User user){
        users.add(user);
    }
    public void issueBook(int bookId,int userId){
        Book book = findByBookId(bookId);
        User user = findByUserId(userId);

        if(book == null){
            System.out.println("Book Not Found ! please enter correct Id ");
            return;
        }
        if(user == null){
            System.out.println("User not Found ! please enter correct Id ");
            return;
        }
        if(book.isIssued()){
            System.out.println("Book already Issued");
            return;
        }
        book.issueBook();
        user.issueBook(book);
        System.out.println("Book : '"+book.getTitle()+"' Issued to : "+user.getName());
    }
    public void returnBook(int bookid,int userid){
        Book book = findByBookId(bookid);
        User user = findByUserId(userid);
        if(book == null){
            System.out.println("Book Not Found ! please enter correct Id ");
            return;
        }
        if(user == null){
            System.out.println("User not Found ! please enter correct Id ");
            return;
        }
        if(!book.isIssued()){
            System.out.println("Book is Not Issued");
            return;
        }
        book.returnBook();
        user.returnBook(book);
        System.out.println("Book : '"+book.getTitle()+"' Returned By : "+user.getName());
    }
    private Book findByBookId(int id){
        for(Book b : books){
            if(b.getId() == id){
                return b;
            }
        }
       return null;
    }
    private User findByUserId(int id){
        for(User u : users){
            if(u.getId()== id){
                return u;
            }
        }
       return null;
    }
    public void showAllBooks(){
        System.out.println("Available Books !!");
        for(Book b : books){
            System.out.println(b);

        }
    }
    public void showAllUsers(){
        System.out.println("Registered Users !!");
        for(User u : users){
            System.out.println(u);
            
        }
    }
    public Book getLastBook(){
        return books.getLast();
    }
    public User getLastUser(){
        return users.getLast();
    }
}
