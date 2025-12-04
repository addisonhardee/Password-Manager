import java.io.*;
import java.util.*;

public class LoginManager implements LoginInterface {

  private Encryption encryption;


  public LoginManager() {
    encryption = new encryption();
  }
  @Override
  public boolean createAccount(String username, String password) {
    try (Scanner scan = new Scanner(new File(FILE_NAME))) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                String[] parts = line.split(",");

                if (parts.length >= 1 && parts[0].equals(username)) {
                    return true;
                }
            }
        } catch (IOException e) {
            return false;
        }
    try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME, true))) {
      out.println(username + "," + encrypted);
        } catch (IOException e) {
            return false;
        }

        return true;
      }
  }
  @Override
   boolean login(String username, String password) {
     try (Scanner scan = new Scanner(new Scanner(new File(FILE_NAME))) {
       while (scan.hasNextLine()) {
         String line = scan.nextLine();
         String[] parts = line.split(",");
         if (parts.length( == 2) {
           
         }
       }
     }
   }
}
