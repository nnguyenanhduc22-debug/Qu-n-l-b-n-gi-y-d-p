package model;

public class SanPham {
    private String maSP, tenSP, maLoai, maNCC, mauSac;
    private int size, soLuongTon;
    private long giaNhap, giaBan;

    public SanPham() {}

    public SanPham(String maSP, String tenSP, String maLoai, String maNCC,
                   int size, String mauSac, long giaNhap, long giaBan, int soLuongTon) {
        this.maSP = maSP; this.tenSP = tenSP; this.maLoai = maLoai; this.maNCC = maNCC;
        this.size = size; this.mauSac = mauSac; this.giaNhap = giaNhap;
        this.giaBan = giaBan; this.soLuongTon = soLuongTon;
    }

    public String getMaSP() { return maSP; }
    public String getTenSP() { return tenSP; }
    public String getMaLoai() { return maLoai; }
    public String getMaNCC() { return maNCC; }
    public int getSize() { return size; }
    public String getMauSac() { return mauSac; }
    public long getGiaNhap() { return giaNhap; }
    public long getGiaBan() { return giaBan; }
    public int getSoLuongTon() { return soLuongTon; }
}
