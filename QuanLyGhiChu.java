package data;

import java.util.ArrayList;

public class QuanLyGhiChu {
    private ArrayList<GhiChu> danhSach;

    public QuanLyGhiChu() {
        danhSach = new ArrayList<>();
    }

    public void themGhiChu(GhiChu g) {
        danhSach.add(g);
    }

    public void hienThiTatCa() {
        for (GhiChu g : danhSach) {
            g.hienThi();
            System.out.println("-------------------");
        }
    }
}
