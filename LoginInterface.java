/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
public interface LoginInterface {
   boolean createAccount(String username, String password);
   boolean login(String username, String password);
}

