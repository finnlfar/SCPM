//this is the class which is used to make the user password entry objects. They can add the website, UnP and store it in an arraylist.

public class PasswordEntry {
    private String website;
    private String username;
    private String password;

    // constructor
    public PasswordEntry(String website, String username, String password) {
        this.website = website;
        this.username = username;
        this.password = password;

    }

    // getters

    // getWebsite to lowercase which supports password searching.
    public String getWebsite() {
        return website.toLowerCase();

    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
