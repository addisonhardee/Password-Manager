/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
public class PasswordGenerator implements PasswordGeneratorInterface {
    private final String SPECIALS = "!@#$%^&*()-_=+[]{}:;,.<>/?";

    public String generate(int len, boolean up, boolean numbers, boolean special) {

        String generated = "";
        while (generated.length() < len) {
            if (up) {
                char letter = (char) ('a' + (int)(Math.random() * 26));

                // 50/50 on whether the letter is uppercase or not.
                if (Math.random() < 0.5) {
                    letter = Character.toUpperCase(letter);
                } else {
                    letter = Character.toLowerCase(letter);
                }
                generated += letter;
                if (generated.length() >= len) {
                    break;
                }
            }
            if (numbers) {
                int next = ('0' + (int) (Math.random() * 10));
                generated += next;
                if (generated.length() >= len) {
                    break;
                 }
            } if (special) {
                int next = (int) (Math.random() * 25);

                generated += SPECIALS.charAt(next);
                 if (generated.length() >= len) {
                    break;
                }
            }
            if (!up) {
                char letter = (char) ('a' + (int)(Math.random() * 26));
                generated += letter;
                if (generated.length() >= len) {
                    break;
                }
            }
            }
        return generated;
    }
}

