package fpoly;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestJUnit{

    @Test
    public void testSetup(){
        String str = "JUnit is working fine";
        assertEquals("JUnit is working fine",str);
    }
}
