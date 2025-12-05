import java.util.List;
public interface PasswordStorageInterface {
    void saveEntry(String owner, PasswordEntry entry);
    void removeEntry(String owner, PasswordEntry entry);
    PasswordEntry findByUsername(String owner, String username);
    List<PasswordEntry> loadAll(String owner);
    PasswordEntry findbyWebsite(String owner, String website);
}
