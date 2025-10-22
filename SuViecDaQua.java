package data;

public class SuViecDaQua extends GhiChu {
    private String thoiGian;
    private String diaDiem;
    private String tenNguoiLienQuan;
    private String ketQua;
    private String danhGia;

    public SuViecDaQua(String ma, String td, String nd, String tg, String dd, String ten, String kq, String dg) {
        super(ma, td, nd);
        this.thoiGian = tg;
        this.diaDiem = dd;
        this.tenNguoiLienQuan = ten;
        this.ketQua = kq;
        this.danhGia = dg;
    }

    @Override
    public void hienThi() {
        System.out.println("=== Sự việc đã qua ===");
        System.out.println("Mã: " + maGhiChu + " | Tiêu đề: " + tieuDe);
        System.out.println("Nội dung: " + noiDung);
        System.out.println("Thời gian: " + thoiGian + " | Địa điểm: " + diaDiem);
        System.out.println("Người liên quan: " + tenNguoiLienQuan);
        System.out.println("Kết quả: " + ketQua + " | Đánh giá: " + danhGia);
    }
}
