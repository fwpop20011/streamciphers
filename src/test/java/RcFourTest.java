import com.streamciphers.rc4.RcFour;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RcFourTest {

    @Test
    void initNotNullTest() {
        RcFour rcFour = new RcFour("key".getBytes());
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
}
