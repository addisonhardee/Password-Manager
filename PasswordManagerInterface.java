/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
public interface PasswordManagerInterface {
  void addPassword(PasswordEntry entry);
  void removePassword(String website);
}
