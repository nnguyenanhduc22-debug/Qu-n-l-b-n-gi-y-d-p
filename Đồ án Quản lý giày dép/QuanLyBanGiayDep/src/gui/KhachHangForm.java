package gui;

import dao.KhachHangDAO;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.KhachHang;

/** Form 4: Quản lý khách hàng (thêm, sửa, xóa, tìm kiếm). */
public class KhachHangForm extends JFrame {
    private final KhachHangDAO dao = new KhachHangDAO();

    private final JTextField txtMa = new JTextField(12), txtTen = new JTextField(20),
        txtSdt = new JTextField(12), txtDiaChi = new JTextField(20),
        txtEmail = new JTextField(20), txtTim = new JTextField(18);

    private final DefaultTableModel model = new DefaultTableModel(
        new String[]{"Mã KH", "Họ tên", "SĐT", "Địa chỉ", "Email"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public KhachHangForm() {
        super("Quản lý khách hàng");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridBagLayout());
        UI.addRow(form, 0, "Mã KH:", txtMa);
        UI.addRow(form, 1, "Họ tên:", txtTen);
        UI.addRow(form, 2, "Số điện thoại:", txtSdt);
        UI.addRow(form, 3, "Địa chỉ:", txtDiaChi);
        UI.addRow(form, 4, "Email:", txtEmail);

        JButton btnThem = new JButton("Thêm"), btnSua = new JButton("Sửa"),
            btnXoa = new JButton("Xóa"), btnMoi = new JButton("Làm mới");
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        btns.add(btnThem); btns.add(btnSua); btns.add(btnXoa); btns.add(btnMoi);

        JPanel left = new JPanel(new BorderLayout());
        left.add(form, BorderLayout.NORTH);
        left.add(btns, BorderLayout.CENTER);

        JButton btnTim = new JButton("Tìm kiếm");
        JPanel search = new JPanel(new FlowLayout(FlowLayout.LEFT));
        search.add(new JLabel("Tìm theo mã/tên/SĐT:"));
        search.add(txtTim);
        search.add(btnTim);

        JPanel right = new JPanel(new BorderLayout());
        right.add(search, BorderLayout.NORTH);
        right.add(new JScrollPane(table), BorderLayout.CENTER);

        add(left, BorderLayout.WEST);
        add(right, BorderLayout.CENTER);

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

        taiBang("");
        setSize(900, 380);
        setLocationRelativeTo(null);
    }

    private static String s(Object o) { return o == null ? "" : o.toString(); }

    private void taiBang(String keyword) {
        try {
            model.setRowCount(0);
            for (KhachHang k : dao.timKiem(keyword)) {
                model.addRow(new Object[]{k.getMaKH(), k.getHoTen(), k.getSoDienThoai(), k.getDiaChi(), k.getEmail()});
            }
        } catch (Exception ex) { UI.loi(this, ex); }
    }

    private void hienLenForm() {
        int r = table.getSelectedRow();
        if (r < 0) return;
        txtMa.setText(s(model.getValueAt(r, 0)));
        txtTen.setText(s(model.getValueAt(r, 1)));
        txtSdt.setText(s(model.getValueAt(r, 2)));
        txtDiaChi.setText(s(model.getValueAt(r, 3)));
        txtEmail.setText(s(model.getValueAt(r, 4)));
        txtMa.setEditable(false);
    }

    private KhachHang docForm() {
        String ma = txtMa.getText().trim(), ten = txtTen.getText().trim(), sdt = txtSdt.getText().trim();
        if (ma.isEmpty() || ten.isEmpty()) { UI.tb(this, "Mã và họ tên không được để trống."); return null; }
        if (!sdt.isEmpty() && !sdt.matches("\\d{9,11}")) { UI.tb(this, "Số điện thoại phải gồm 9-11 chữ số."); return null; }
        String email = txtEmail.getText().trim();
        if (!email.isEmpty() && !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) { UI.tb(this, "Email không hợp lệ."); return null; }
        return new KhachHang(ma, ten, sdt.isEmpty() ? null : sdt, txtDiaChi.getText().trim(), email);
    }

    private void them() {
        KhachHang k = docForm();
        if (k == null) return;
        try { dao.them(k); UI.tb(this, "Thêm thành công."); lamMoi(); }
        catch (Exception ex) { UI.loi(this, ex); }
    }

    private void sua() {
        if (txtMa.isEditable()) { UI.tb(this, "Hãy chọn một khách hàng trong bảng để sửa."); return; }
        KhachHang k = docForm();
        if (k == null) return;
        try { if (dao.sua(k) > 0) UI.tb(this, "Sửa thành công."); lamMoi(); }
        catch (Exception ex) { UI.loi(this, ex); }
    }

    private void xoa() {
        if (txtMa.isEditable()) { UI.tb(this, "Hãy chọn một khách hàng trong bảng để xóa."); return; }
        if (!UI.xacNhan(this, "Bạn có chắc muốn xóa khách hàng " + txtMa.getText() + "?")) return;
        try { if (dao.xoa(txtMa.getText().trim()) > 0) UI.tb(this, "Xóa thành công."); lamMoi(); }
        catch (Exception ex) { UI.loi(this, ex); }
    }

    private void lamMoi() {
        for (JTextField t : new JTextField[]{txtMa, txtTen, txtSdt, txtDiaChi, txtEmail, txtTim}) t.setText("");
        txtMa.setEditable(true);
        table.clearSelection();
        taiBang("");
    }
}
