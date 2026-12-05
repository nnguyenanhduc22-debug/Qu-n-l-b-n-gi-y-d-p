package gui;

import dao.SanPhamDAO;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.SanPham;

/** Form 3: Quản lý sản phẩm (thêm, sửa, xóa, tìm kiếm). */
public class SanPhamForm extends JFrame {
    private final SanPhamDAO dao = new SanPhamDAO();

    private final JTextField txtMa = new JTextField(12), txtTen = new JTextField(20),
        txtSize = new JTextField(6), txtMau = new JTextField(10),
        txtGiaNhap = new JTextField(10), txtGiaBan = new JTextField(10),
        txtTon = new JTextField(6), txtTim = new JTextField(18);
    private final JComboBox<UI.Item> cboLoai = new JComboBox<>();
    private final JComboBox<UI.Item> cboNCC = new JComboBox<>();

    private final DefaultTableModel model = new DefaultTableModel(
        new String[]{"Mã SP", "Tên SP", "Loại", "NCC", "Size", "Màu", "Giá nhập", "Giá bán", "Tồn"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public SanPhamForm() {
        super("Quản lý sản phẩm");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // --- Khung nhập liệu
        JPanel form = new JPanel(new GridBagLayout());
        UI.addRow(form, 0, "Mã SP:", txtMa);
        UI.addRow(form, 1, "Tên SP:", txtTen);
        UI.addRow(form, 2, "Loại:", cboLoai);
        UI.addRow(form, 3, "Nhà cung cấp:", cboNCC);
        UI.addRow(form, 4, "Size:", txtSize);
        UI.addRow(form, 5, "Màu sắc:", txtMau);
        UI.addRow(form, 6, "Giá nhập:", txtGiaNhap);
        UI.addRow(form, 7, "Giá bán:", txtGiaBan);
        UI.addRow(form, 8, "Số lượng tồn:", txtTon);

        JButton btnThem = new JButton("Thêm"), btnSua = new JButton("Sửa"),
            btnXoa = new JButton("Xóa"), btnMoi = new JButton("Làm mới");
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        btns.add(btnThem); btns.add(btnSua); btns.add(btnXoa); btns.add(btnMoi);

        JPanel left = new JPanel(new BorderLayout());
        left.add(form, BorderLayout.NORTH);
        left.add(btns, BorderLayout.CENTER);

        // --- Khung tìm kiếm
        JButton btnTim = new JButton("Tìm kiếm");
        JPanel search = new JPanel(new FlowLayout(FlowLayout.LEFT));
        search.add(new JLabel("Tìm theo mã/tên:"));
        search.add(txtTim);
        search.add(btnTim);

        JPanel right = new JPanel(new BorderLayout());
        right.add(search, BorderLayout.NORTH);
        right.add(new JScrollPane(table), BorderLayout.CENTER);

        add(left, BorderLayout.WEST);
        add(right, BorderLayout.CENTER);

        // --- Sự kiện
        btnThem.addActionListener(e -> them());
        btnSua.addActionListener(e -> sua());
        btnXoa.addActionListener(e -> xoa());
        btnMoi.addActionListener(e -> lamMoi());
        btnTim.addActionListener(e -> taiBang(txtTim.getText()));
        txtTim.addActionListener(e -> taiBang(txtTim.getText()));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) hienLenForm();
        });

        taiDanhMuc();
        taiBang("");
        setSize(1000, 460);
        setLocationRelativeTo(null);
    }

    private void taiDanhMuc() {
        try {
            for (String[] r : dao.layDanhMuc("LoaiSanPham", "MaLoai", "TenLoai")) cboLoai.addItem(new UI.Item(r[0], r[1]));
            for (String[] r : dao.layDanhMuc("NhaCungCap", "MaNCC", "TenNCC")) cboNCC.addItem(new UI.Item(r[0], r[1]));
        } catch (Exception ex) { UI.loi(this, ex); }
    }

    private void taiBang(String keyword) {
        try {
            model.setRowCount(0);
            List<SanPham> ds = dao.timKiem(keyword);
            for (SanPham s : ds) {
                model.addRow(new Object[]{s.getMaSP(), s.getTenSP(), s.getMaLoai(), s.getMaNCC(),
                    s.getSize(), s.getMauSac(), s.getGiaNhap(), s.getGiaBan(), s.getSoLuongTon()});
            }
        } catch (Exception ex) { UI.loi(this, ex); }
    }

    private void hienLenForm() {
        int r = table.getSelectedRow();
        if (r < 0) return;
        txtMa.setText(model.getValueAt(r, 0).toString());
        txtTen.setText(model.getValueAt(r, 1).toString());
        UI.chonItem(cboLoai, model.getValueAt(r, 2).toString());
        UI.chonItem(cboNCC, model.getValueAt(r, 3).toString());
        txtSize.setText(model.getValueAt(r, 4).toString());
        Object mau = model.getValueAt(r, 5);
        txtMau.setText(mau == null ? "" : mau.toString());
        txtGiaNhap.setText(model.getValueAt(r, 6).toString());
        txtGiaBan.setText(model.getValueAt(r, 7).toString());
        txtTon.setText(model.getValueAt(r, 8).toString());
        txtMa.setEditable(false); // không cho sửa khóa chính
    }

    /** Đọc dữ liệu từ form, kiểm tra hợp lệ; trả về null nếu có lỗi. */
    private SanPham docForm() {
        try {
            String ma = txtMa.getText().trim(), ten = txtTen.getText().trim();
            if (ma.isEmpty() || ten.isEmpty()) { UI.tb(this, "Mã và tên sản phẩm không được để trống."); return null; }
            if (cboLoai.getSelectedItem() == null || cboNCC.getSelectedItem() == null) {
                UI.tb(this, "Chưa có danh mục loại / nhà cung cấp."); return null;
            }
            int size = Integer.parseInt(txtSize.getText().trim());
            long gn = Long.parseLong(txtGiaNhap.getText().trim());
            long gb = Long.parseLong(txtGiaBan.getText().trim());
            int ton = Integer.parseInt(txtTon.getText().trim());
            if (size < 30 || size > 48) { UI.tb(this, "Size phải từ 30 đến 48."); return null; }
            if (gn < 0 || gb < 0 || ton < 0) { UI.tb(this, "Giá và số lượng không được âm."); return null; }
            return new SanPham(ma, ten, ((UI.Item) cboLoai.getSelectedItem()).ma,
                ((UI.Item) cboNCC.getSelectedItem()).ma, size, txtMau.getText().trim(), gn, gb, ton);
        } catch (NumberFormatException ex) {
            UI.tb(this, "Size, giá nhập, giá bán, số lượng tồn phải là số.");
            return null;
        }
    }

    private void them() {
        SanPham s = docForm();
        if (s == null) return;
        try {
            dao.them(s);
            UI.tb(this, "Thêm thành công.");
            lamMoi();
        } catch (Exception ex) { UI.loi(this, ex); }
    }

    private void sua() {
        if (txtMa.isEditable()) { UI.tb(this, "Hãy chọn một sản phẩm trong bảng để sửa."); return; }
        SanPham s = docForm();
        if (s == null) return;
        try {
            if (dao.sua(s) > 0) UI.tb(this, "Sửa thành công.");
            lamMoi();
        } catch (Exception ex) { UI.loi(this, ex); }
    }

    private void xoa() {
        if (txtMa.isEditable()) { UI.tb(this, "Hãy chọn một sản phẩm trong bảng để xóa."); return; }
        if (!UI.xacNhan(this, "Bạn có chắc muốn xóa sản phẩm " + txtMa.getText() + "?")) return;
        try {
            if (dao.xoa(txtMa.getText().trim()) > 0) UI.tb(this, "Xóa thành công.");
            lamMoi();
        } catch (Exception ex) { UI.loi(this, ex); }
    }

    private void lamMoi() {
        for (JTextField t : new JTextField[]{txtMa, txtTen, txtSize, txtMau, txtGiaNhap, txtGiaBan, txtTon, txtTim}) t.setText("");
        txtMa.setEditable(true);
        if (cboLoai.getItemCount() > 0) cboLoai.setSelectedIndex(0);
        if (cboNCC.getItemCount() > 0) cboNCC.setSelectedIndex(0);
        table.clearSelection();
        taiBang("");
    }
}
