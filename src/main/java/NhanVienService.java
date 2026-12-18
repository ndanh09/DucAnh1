import java.util.ArrayList;

public class NhanVienService {
    ArrayList<NhanVien> dsSinhVien = new ArrayList<>();
    public void validate(NhanVien nv){
        if (nv.getLuong()<0){
            throw new IllegalArgumentException("Lương không hợp lệ");
        }
        if(nv.getTuoi()<0){
            throw new IllegalArgumentException("Tuổi không hợp lệ");
        }
        if(nv.getHoTen() == null || nv.getHoTen().trim().isEmpty()){
            throw new IllegalArgumentException("Họ tên không tồn tại!");
        }
        if(nv.getMaNV() == null || nv.getHoTen().trim().isEmpty()){
            throw new IllegalArgumentException("Mã nhân viên không tồn tại!");
        }
        if(nv.getPhongBan()== null || nv.getPhongBan().trim().isEmpty()){
            throw new IllegalArgumentException("Phòng ban không tồn tại!");
        }
    }
    public void themNV(NhanVien nv){
        validate(nv);
        dsSinhVien.add(nv);
    }
    public void suaNV(String maNV, int luongNVMoi){
        if(luongNVMoi < 0){
            throw new IllegalArgumentException("Luong am");
        }
        for (NhanVien nv : dsSinhVien){
            if (nv.getMaNV                                                                                                                                                      ().equals(maNV)){
                nv.setLuong(luongNVMoi);
            }
        }
    }
}
