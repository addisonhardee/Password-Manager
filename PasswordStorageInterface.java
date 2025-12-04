public interface PasswordStorageInterface {
    void save(PasswordEntry entry);
    PasswordEntry find(String username);
}
