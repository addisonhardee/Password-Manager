import java.io.*;
import java.util.*;

public class LoginManager implements LoginInterface {
  private static final String FILE_NAME = "Users.txt";
  private Encryption encryption;


  public LoginManager() {
    encryption = new Encryption();
  }
  
  @Override
  public boolean createAccount(String username, String password) {
    try (Scanner scan = new Scanner(new File(FILE_NAME))) {
      
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                String[] parts = line.split(",");

                if (parts.length >= 1 && parts[0].equals(username)) {
                    return false;
                }
            }
        } catch (IOException e) {
            return false;
        }
        String encryptedPassword = encryption.encrypt(password);
    
    try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME, true))) {
        out.println(username + "," + encrypted);
    } catch (IOException e) {
        return false;
    }

      return true;
 }
  
 @Override
 public boolean login(String username, String password) {
     try (Scanner scan = new Scanner(new Scanner(new File(FILE_NAME))) {
       while (scan.hasNextLine()) {
         String line = scan.nextLine();
         String[] parts = line.split(",");
         if (parts.length == 2 && parts[0].equals(username)) {
           String storedEncrypted = parts[1];
           String decrypted = encryption.dencrypt(storedEncrypted);
                    return decrypted.equals(password);
         }
        }

      } catch (IOException e) {
            return false;
  }

        return false;
    }
}
