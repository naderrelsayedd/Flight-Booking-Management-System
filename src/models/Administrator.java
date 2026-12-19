package models;
public class Administrator extends User {

    public Administrator(String userId, String username, String password, String name) {
        super(userId, username, password, name);
    }

    @Override
    public void login() {
        System.out.println("Administrator " + getName() + " logged in.");
    }

    @Override
    public void logout() {
        System.out.println("Administrator " + getName() + " logged out.");
    }

    @Override
    public String getRole() {
        return "Administrator";
    }

    public void manageUsers() {
        System.out.println("Administrator is managing users...");
    }
}
