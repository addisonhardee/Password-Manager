import java.util.list;
public interface PasswordStorageInterface {
    void saveEntry(String owner, PasswordEntry entry);
    PasswordEntry findByUsername(String owner, String username);
    List<PasswordEntry> loadAll(String owner);
}
