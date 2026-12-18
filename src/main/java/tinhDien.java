public class tinhDien {
    public int tinhSoDien(int soDien){
        if(soDien < 0){
            throw new IllegalArgumentException("So Dien khong hop le");
        }
        if (soDien <= 50){
            return 1800;
        }
        if (soDien <= 100){
            return 2000;
        }
        return 2500;
    }
}
