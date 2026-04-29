import com.streamciphers.rc4.RcFour;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RcFourTest {
    String input = "Hello World!";
    String inputEncoded = "43 09 58 81 4b af 2c 25 3a 27 6c 5a ";
    final String key = "key";

    @Test
    void initNotNullTest() {
        RcFour rcFour = new RcFour(key.getBytes());
        assertNotNull(rcFour);
    }

    @Test
    void initEmptyKeyTest() {
        assertThrows(IllegalArgumentException.class, () -> new RcFour("".getBytes()));
    }

    @Test
    void initNullKeyTest(){
        assertThrows(IllegalArgumentException.class, () -> new RcFour(null));
    }

    @Test
    void initToLargeKeyTest(){
        byte[] key = new byte[257];
        assertThrows(IllegalArgumentException.class, () -> new RcFour(key));
    }

    @Test void encodeTest(){
        RcFour rcFour = new RcFour(key.getBytes());
        byte[] encoded = rcFour.encode(input.getBytes());
        System.out.println("----- Key -----");
        System.out.println(byteToHex(key.getBytes()));
        System.out.println("----- Input -----");
        System.out.println(input);
        System.out.println("----- Encoded -----");
        System.out.println(byteToHex(encoded));
        assertEquals(inputEncoded, byteToHex(encoded));
    }

    @Test void decodeTest(){
        RcFour rcFour = new RcFour(key.getBytes());
        byte[] encoded = rcFour.encode(input.getBytes());
        System.out.println("----- Key -----");
        System.out.println(byteToHex(key.getBytes()));
        System.out.println("----- Input -----");
        System.out.println(input);
        System.out.println("----- Encoded -----");
        System.out.println(byteToHex(encoded));
        assertEquals(inputEncoded, byteToHex(encoded));
        byte[] decoded = rcFour.decode(encoded);
        System.out.println("----- Decoded -----");
        System.out.println(new String(decoded));
        assertEquals(input, new String(decoded));
    }


    // ---------------- Helper methods ---------------- //

    /**
     * Converts a byte to a hex string
     * @param b byte
     * @return hex String
     */
    String byteToHex(byte b) {
        return String.format("%02x", b);
    }

    /**
     * Converts a byte array to a hex string
     * @param b byte array
     * @return hex string
     */
    String byteToHex(byte[] b) {
        if (b == null) throw new IllegalArgumentException("Byte array must not be null");

        StringBuilder sb = new StringBuilder();
        for(byte bb : b) {
            sb.append(byteToHex(bb));
            sb.append(" ");
        }
        return sb.toString();
    }
}
