public class tinhPhiGuiXe {
    public float tinhSoGio( float soGio){
        if(soGio <= 0 || soGio > 24){
            throw new IllegalArgumentException("Giờ không hợp lệ");
        }
        if(soGio <= 2){
            return 5000;
        }
        if (soGio<= 8){
            return 10000;
        }
            return 20000;
    }
}
