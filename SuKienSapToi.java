package data;

public class SuKienSapToi extends GhiChu {
    private String thoiGianDienRa;
    private String diaDiem;
    private boolean xacNhanThamGia;
    private String amThanh;

    public SuKienSapToi(String ma, String td, String nd, String tg, String dd, boolean xn, String am) {
        super(ma, td, nd);
        this.thoiGianDienRa = tg;
        this.diaDiem = dd;
        this.xacNhanThamGia = xn;
        this.amThanh = am;
    }

    @Override
    public void hienThi() {
        System.out.println("=== Sự kiện sắp tới ===");
        System.out.println("Mã: " + maGhiChu + " | Tiêu đề: " + tieuDe);
        System.out.println("Nội dung: " + noiDung);
        System.out.println("Thời gian diễn ra: " + thoiGianDienRa + " | Địa điểm: " + diaDiem);
        System.out.println("Xác nhận tham gia: " + (xacNhanThamGia ? "Có" : "Không"));
        System.out.println("Âm thanh nhắc: " + amThanh);
    }
}
