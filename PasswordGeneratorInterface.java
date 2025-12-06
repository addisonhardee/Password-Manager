/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
public interface PasswordGeneratorInterface {
  String generate(int len, boolean up, boolean numbers, boolean special);
}

