package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class ChuoiTienIchTest {
    
    private final ChuoiTienIch c = new ChuoiTienIch();

    @Test
    void testDaoNguoc() {
        assertEquals("cba", c.daoNguoc("abc"));
    }

    @ParameterizedTest(name = "{0} la chuoi doi xung")
    @ValueSource(strings = {"aba", "level", "radar", "x"})
    void testLaDoiXung(String s) {
        assertTrue(c.laDoiXung(s));
    }

    @ParameterizedTest(name = "{0} co {1} nguyen am")
    @CsvSource({
        "java, 2",
        "fpoly, 2",
        "xyz, 3",
        "bcd, 0"
    })
    void testDemNguyenAm(String s, int mongDoi) {
        assertEquals(mongDoi, c.demNguyenAm(s));
    }   
   
}
