package Utils;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class GeneralUtils {

    public static String hashMd5(String username, String password) {
        String source = username + password;
        try {
            // יצירת ה-Hash בפורמט בייטים
            byte[] hashBytes = MessageDigest.getInstance("MD5").digest(source.getBytes("UTF-8"));

            // המרה של הבייטים למחרוזת (String) של אותיות ומספרים (Hex)
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02X", b));
            }
            return sb.toString();

        } catch (NoSuchAlgorithmException | UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

}
