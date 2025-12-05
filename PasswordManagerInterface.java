public interface PasswordManagerInterface {
  void addPassword(PasswordEntry entry);
  void removePassword(String website);
}
