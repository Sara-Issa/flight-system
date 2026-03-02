/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

/**
 *
 * @author user
 */
public class User {

    private int userId;
    private String email;
    private String username;
    private String password;
    private boolean isLoggedIn;
    
//    this constructor works as the registration
    public User(int userId, String email, String username, String password) {
        this.userId = userId;
        this.email = email;
        this.username = username;
        this.password = password;
        this.isLoggedIn = true;
    }


    public void login(String username, String password) {
        if (this.username.equals(username)) {
            if (this.password.equals(password)) {
                System.out.println("You're logged in.");
                this.isLoggedIn = true;
            } else {
                System.out.println("Incorrect password.");
            }
        } else {
            System.out.println("Incorrect username.");
        }
    }

    public void logout() {
        if (this.isLoggedIn) {
            System.out.println("You're logged out.");
            this.isLoggedIn = false;
        } else {
            System.out.println("You're still logged in.");
        }
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean getIsLoggedIn() {
        return isLoggedIn;
    }

    public void setIsLoggedIn(boolean isLoggedIn) {
        this.isLoggedIn = isLoggedIn;
    }
    
    

}
