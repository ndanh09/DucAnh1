import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class tinhDienTest {
    public tinhDien tinhDien1;
    @BeforeEach
    public void setUp(){
        tinhDien1 = new tinhDien();
    }
    @Test
    public void hople1(){
        int thucTe = tinhDien1.tinhSoDien(10);
        assertEquals(1800, thucTe);
    }
    @Test
    public void khonghople1(){
        assertThrows(IllegalArgumentException.class, ()-> tinhDien1.tinhSoDien(-1));
    }
}