import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class tinhPhiGuiXeTest {
    public tinhPhiGuiXe tinhPhiGuiXe1;
    @BeforeEach
    public void setUp(){
        tinhPhiGuiXe1 = new tinhPhiGuiXe();
    }
    @Test
    public void hople1() {
        float thucTe = tinhPhiGuiXe1.tinhSoGio(1f);
        assertEquals(5000, thucTe);
    }
    @Test
    public void khonghople1(){
        assertThrows(IllegalArgumentException.class, ()-> tinhPhiGuiXe1.tinhSoGio(25));
    }

}