/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
public class PasswordStrength implements PasswordStrengthInterface {

  public int evaluateStrength(String password) {
    boolean hasUpper = false;
    boolean hasLower = false;
    boolean hasDigit = false;
    boolean hasSpecial = false;
    int score = 0;
    if (password.length() >= 10) {
      score += 20;
    }
    else if (password.length() >= 8) {
      score += 10;
    }
    else score += 5;

    for (char c : password.toCharArray()) {
      if (Character.isUpperCase(c)) {
        hasUpper = true;
      }
      else if (Character.isLowerCase(c)) {
        hasLower = true;
      }
      else if (Character.isDigit(c)) {
        hasDigit = true;
      }
      else if (!Character.isLetterOrDigit(c)) {
        hasSpecial = true;
      }
    }
    if (hasUpper) score += 15;
    if (hasLower) score += 15;
    if (hasDigit) score += 20;
    if (hasSpecial) score += 30;

    return score;
  }
}
