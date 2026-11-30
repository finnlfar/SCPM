//this is the class which is used to make the user password entry objects. They can add the website, UnP and store it in an array.

public class passwordEntry {
    private String website;
    private String username;
    private String password;

   // constructor
   public passwordEntry(String website, String username, String password) {
       this.website = website;
       this.username = username;
       this.password = password;

   }

   //getters & setters

   //getWebsite to lowercase so input can be formatted into a searchable function.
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
