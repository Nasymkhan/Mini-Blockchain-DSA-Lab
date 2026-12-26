import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
public final class HashUtil {
 private HashUtil(){}
 public static String sha256(String input) {
  try {
   MessageDigest digest=MessageDigest.getInstance("SHA-256");
   byte[] bytes=digest.digest(input.getBytes(StandardCharsets.UTF_8));
   StringBuilder hex=new StringBuilder();
   for(byte value:bytes) {
    String part=Integer.toHexString(0xff&value);
    if(part.length()==1) hex.append('0');
    hex.append(part);
   }
   return hex.toString();
  } catch(NoSuchAlgorithmException exception) {
   throw new IllegalStateException("SHA-256 is not available.",exception);
  }
 }
}