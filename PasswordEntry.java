/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
public class PasswordEntry implements PasswordEntryInterface {
    private String owner;
    private String website;
    private String username;
    private String email;
    private String password;

    public PasswordEntry(String owner, String website, String username, String email, String password) {
        this.owner = owner;
        this.website = website;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    @Override
    public String getOwner() {
        return owner;
    }

    @Override
    public String getWebsite() {
        return website;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    public void setPassword(String newPassword) {
        this.password = newPassword;
    }
}

