package model;

public class KhachHang {
    private String maKH, hoTen, soDienThoai, diaChi, email;

    public KhachHang() {}

    public KhachHang(String maKH, String hoTen, String soDienThoai, String diaChi, String email) {
        this.maKH = maKH; this.hoTen = hoTen; this.soDienThoai = soDienThoai;
        this.diaChi = diaChi; this.email = email;
    }

    public String getMaKH() { return maKH; }
    public String getHoTen() { return hoTen; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getDiaChi() { return diaChi; }
    public String getEmail() { return email; }
}
