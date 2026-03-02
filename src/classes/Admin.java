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
public class Admin extends User {
    private String adminId;
    private String title;
    
    private final String role = "ADMIN";

    public Admin( int userId, String adminId,String username, String email, String password, String title) {
        super(userId, email, username, password);
        this.adminId = adminId;
        this.title = title;
    }

    @Override
    public void login(String username, String password) {
        System.out.println("Admin login:");
        super.login(username, password);
    }

    @Override
    public void logout() {
        System.out.println("Admin logout:");
        super.logout();
    }

    // Method to register a new user
    public User registerUser(int userId, String email, String username, String password) {
        System.out.println("Admin " + this.getUsername() + " is registering a new user.");
        return new User(userId, email, username, password);
    }

    // Method to manage flights
    public void manageFlights() {
        System.out.println(this.getUsername() + " is managing flights.");
    }

    // Method to manage users
    public void manageUsers() {
        System.out.println(this.getUsername() + " is managing users.");
    }

    // Method to generate reports
    public void generateReports() {
        System.out.println(this.getUsername() + " is generating reports.");
    }

    public String getAdminId() {
        return adminId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }



}
