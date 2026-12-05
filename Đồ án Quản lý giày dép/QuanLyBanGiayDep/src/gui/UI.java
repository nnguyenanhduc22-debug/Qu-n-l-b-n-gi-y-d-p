package gui;

import java.awt.*;
import javax.swing.*;

/** Hàm tiện ích dựng giao diện. */
class UI {
    static void addRow(JPanel p, int row, String label, JComponent field) {
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.gridy = row;
        g.anchor = GridBagConstraints.WEST;
        g.gridx = 0;
        p.add(new JLabel(label), g);
        g.gridx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        p.add(field, g);
    }

    static void loi(Component parent, Exception ex) {
        String m = ex.getMessage() == null ? ex.toString() : ex.getMessage();
        if (m.contains("REFERENCE constraint") || m.contains("FOREIGN KEY")) {
            m = "Không thể xóa/sửa vì dữ liệu đang được sử dụng ở bảng khác.";
        } else if (m.contains("PRIMARY KEY") || m.contains("UNIQUE")) {
            m = "Mã hoặc giá trị bị trùng, vui lòng nhập giá trị khác.";
        }
        JOptionPane.showMessageDialog(parent, m, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    static void tb(Component parent, String m) {
        JOptionPane.showMessageDialog(parent, m, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }

    static boolean xacNhan(Component parent, String m) {
        return JOptionPane.showConfirmDialog(parent, m, "Xác nhận",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    /** Mục trong ComboBox: lưu mã, hiển thị tên. */
    static class Item {
        final String ma, ten;
        Item(String ma, String ten) { this.ma = ma; this.ten = ten; }
        @Override public String toString() { return ten; }
    }

    static void chonItem(JComboBox<Item> cb, String ma) {
        for (int i = 0; i < cb.getItemCount(); i++) {
            if (cb.getItemAt(i).ma.equals(ma)) { cb.setSelectedIndex(i); return; }
        }
    }
}
