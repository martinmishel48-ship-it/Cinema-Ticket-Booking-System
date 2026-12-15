package Shows;
import java.util.ArrayList;

public class User {
private static int counter = 1;
private final int id;
protected String username;
protected String password;
private boolean loggedIn;
private static ArrayList<User> users = new ArrayList<>();

public User(String username, String password) {  
    this.id = counter++;  
    this.username = username;  
    this.password = password;  
}  

public static User signup(String username, String password) {  
      if (username == null || username.isBlank() || password == null || password.isBlank()) {  
             System.out.println("Username and password are required");  
             return null;  
           }  
       if (password.length() < 8) {  
              System.out.println("Password must be 8 characters or more");  
              return null;  
            }  

       for (User x : users) {    
               if (x.username.equalsIgnoreCase(username)) {    
                        System.out.println("Username already taken");    
                         return null;    
                   }    
            }  
User newUser = new User(username, password);    
users.add(newUser);    
System.out.println("Signed up successfully");    
return newUser;  

}  

public boolean login(String user, String pass) {  
if (username.equalsIgnoreCase(user) && password.equals(pass)) {  
    loggedIn = true;  
    return true;  
}  
return false;  
}  

public void logout() {  
    loggedIn = false;  
    System.out.println("Logged out");  
}  

public void modify(String newUsername, String newPassword) {  
  if (newUsername == null || newUsername.isBlank() || newPassword == null || newPassword.isBlank()) {  
      System.out.println("Invalid input, Username and Password can't be empty");  
      return;  
    }  
    if (newPassword.length() < 8) {  
       System.out.println("Password must be 8 characters or more");  
        return;  
      }  
    for(User y : users){  
        if (y != this && y.username.equalsIgnoreCase(newUsername)) {    
                        System.out.println("Username already taken");    
                         return;    
                   }    
}  
    username = newUsername;  
    password = newPassword;  
}  

public Movies search(String name) {
    if (name != null) {
        for (Movies movie : Movies.getMovies()) {
            if (movie.name != null && movie.name.toLowerCase().contains(name.toLowerCase())) {
                System.out.println("Found: " + movie.getMovieID() + " - " + movie.name);
                return movie;
            }
        }
    }
    System.out.println("No movie found");
    return null;
}  

public int getID() { return id; }  
public String getUsername() { return username; }

}