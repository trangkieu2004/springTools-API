package edu.thanglong.domain.model;

public class Vang {
    private String maVang;   // khóa chính
    private String loaiVang;
    private double giaVang;

    public Vang() {}

    public Vang(String maVang, String loaiVang, double giaVang) {
        this.maVang = maVang;
        this.loaiVang = loaiVang;
        this.giaVang = giaVang;
    }

    public String getMaVang() {
        return maVang;
    }

    public void setMaVang(String maVang) {
        this.maVang = maVang;
    }

    public String getLoaiVang() {
        return loaiVang;
    }

    public void setLoaiVang(String loaiVang) {
        this.loaiVang = loaiVang;
    }

    public double getGiaVang() {
        return giaVang;
    }

    public void setGiaVang(double giaVang) {
        this.giaVang = giaVang;
    }
}

