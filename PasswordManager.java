/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
import java.util.ArrayList;
import java.util.*;

public class PasswordManager implements PasswordManagerInterface {
  private List<PasswordEntry> entries;

  public PasswordManager() {
    entries = new ArrayList<>();
  }

  @Override
  public void addPassword(PasswordEntry entry) {
    entries.add(entry);
  }

  @Override
  public void removePassword(String website) {
    for (int i = 0; i < entries.size(); i++) {
      if (entries.get(i).getWebsite().equals(website)) {
        entries.remove(i);
        break;
      }
    }
  }

  public List<PasswordEntry> getEntries() {
    return entries;
  }
}

