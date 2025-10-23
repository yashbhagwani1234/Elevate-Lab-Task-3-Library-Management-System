package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class User {
    private int userId;
    private String name;
    private List<Book> issuedBooks;
    User(int id,String name){
        this.userId = id;
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }
    public int getId(){
        return userId;
    }
    public String getName(){
        return name;
    }
    public List<Book> getIssuedBooks(){
        return issuedBooks;
    }
    public void issueBook(Book book){
        issuedBooks.add(book);
    }
    public void returnBook(Book book){
        issuedBooks.remove(book);
    }
    @Override
    public String toString(){
        return "User Id: "+userId+", Name: "+name+", IssuedBooks: "+issuedBooks.size();
    }
}
