import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {
    public NhanVienService NhanVienService1;
    NhanVien nv;
        @BeforeEach
        public void setUp(){
            NhanVienService1 = new NhanVienService();
            nv = new NhanVien("NV01", "Nguyễn Đức Anh", 18, 1200, "PB01");
            NhanVienService1.themNV(nv);
        }
        @Test
        public void hople1(){
            NhanVienService1.suaNV("NV01", 1300);
            assertEquals(1300, nv.getLuong());
        }
        @Test
    public void khonghople1(){
            assertThrows(IllegalArgumentException.class, () -> NhanVienService1.suaNV("NV01", -1));
        }

}