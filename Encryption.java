/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
public class Encryption implements EncryptionInterface {
// XOR Encryption seemed like the best way to encrypt the passwords for this code. 
// I was going to use a caesar cypher, but it did not seem secure enough. 
//And this enxryption is reversible unlike hashing.
  
    private final char KEY = 'c';

    @Override
    public String encrypt(String password) {
        char[] chars = password.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] ^= KEY;
        }
        return new String(chars);
    }

    @Override
    public String dencrypt(String encrypted) {
        char[] chars = encrypted.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] ^= KEY;
        }
        return new String(chars);
    }
}


