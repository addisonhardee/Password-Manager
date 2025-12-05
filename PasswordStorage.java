import java.io*;
import java.util.ArrayList;
import java.util.List;

public class PasswordStorage implements PasswordStorageInterface {

  private String FILE_NAME = "Passwords.txt"
  private Encryption encryption = new Encryption();

  @Override
  public void saveEntry(String owner, PasswordEntry entry) {
    try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
      String encrypted = encryption.encrypt(entry.getPassword());
      fw.write(owner + "," + entry.getWebsite() + "," + entry.getUsername() + "," +
      entry.getEmail() + "," + encryptedPass + "\n");
    } catch (Exception e) {
      e.printStackTrace();
  }
  }

  @Override
  publice PasswordEntry findbyWebsite(String owner, String website) {
    List<PasswordEntry> list = loadAll(owner);
    for (PasswordEntry entry : list) {
      if (entry.getWebsite.equalsIgnoreCase(website)) {
        return entry;
      }
    }
    return null;
  }

  @Override
  publice List<PasswordEntry> loadAll(String owner) {
    List<PasswordEntry> result = new ArrayList<>();
    try (BufferedRead br = new BufferedReader(new FileReader(FILE_NAME))) {
      String line;
      while ((line = br.readLine()) != null) {
        String[] p = line.split(",");
        if (p.length == 5 && p[0].equals(pwner)) {
          String decrypted = encryption.dencrypt(p[4]);
          PasswordEntry entry = new PasswordEntry(p[1], p[2], p[3], decrypted);
          result.add(entry);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return result;
  }
}
