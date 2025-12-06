/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PasswordStorage implements PasswordStorageInterface {

  private String FILE_NAME = "Passwords.txt";
  private Encryption encryption = new Encryption();

  @Override
  public void saveEntry(String owner, PasswordEntry entry) {
    try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
      String encrypted = encryption.encrypt(entry.getPassword());
      fw.write(owner + "," + entry.getWebsite() + "," + entry.getUsername() + "," +
      entry.getEmail() + "," + encrypted + "\n");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Override
  public void removeEntry(String owner, PasswordEntry entry) {
      List<PasswordEntry> entries = loadAll(owner);
      if (entries != null) {
          for (int i = 0; i < entries.size(); i++) {
              PasswordEntry ent = entries.get(i);
              if (ent.getWebsite().equals(entry.getWebsite()) &&
                      ent.getUsername().equals(entry.getUsername()) &&
                      ent.getEmail().equals(entry.getEmail())) {
                  entries.remove(i);
                  break;
              }
          }
      }

      try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
              Encryption encryption = new Encryption();
              for (PasswordEntry ent :entries) {
                  String encrypted = encryption.encrypt(ent.getPassword());
                  bw.write(ent.getOwner() + "," + ent.getWebsite() + "," + ent.getUsername()
                          + "," + ent.getEmail() + "," + encrypted + "\n");
              }
          }
       catch (Exception e) {
          e.printStackTrace();
      }
  }
  @Override
  public PasswordEntry findByUsername(String owner, String username) {
      List<PasswordEntry> all = loadAll(owner);
      for (PasswordEntry entry : all) {
          if (entry.getUsername().equals(username)) {
              return entry;
          }
      }
      return null;
  }

  @Override
  public PasswordEntry findbyWebsite(String owner, String website) {
    List<PasswordEntry> list = loadAll(owner);
    for (PasswordEntry entry : list) {
      if (entry.getWebsite().equalsIgnoreCase(website)) {
        return entry;
      }
    }
    return null;
  }

  @Override
  public List<PasswordEntry> loadAll(String owner) {
    List<PasswordEntry> result = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
      String line;
      while ((line = br.readLine()) != null) {
        String[] p = line.split(",");
        if (p.length == 5 && p[0].equals(owner)) {
          String decrypted = encryption.dencrypt(p[4]);
          PasswordEntry entry = new PasswordEntry(p[0], p[1], p[2], p[3], decrypted);
          result.add(entry);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return result;
  }
}
