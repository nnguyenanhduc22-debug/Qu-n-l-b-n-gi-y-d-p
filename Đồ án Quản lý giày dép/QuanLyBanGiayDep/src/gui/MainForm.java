package gui;

import java.awt.*;
import javax.swing.*;

/** Form 2: Màn hình chính (menu chức năng). */
public class MainForm extends JFrame {

    public MainForm(String user, String vaiTro) {
        super("Quản lý bán giày dép");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lbl = new JLabel("Xin chào " + user + " (" + vaiTro + ")", SwingConstants.CENTER);
        lbl.setFont(lbl.getFont().deriveFont(Font.BOLD, 16f));
        lbl.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        JButton btnSP = new JButton("Quản lý sản phẩm");
        JButton btnKH = new JButton("Quản lý khách hàng");
        JButton btnOut = new JButton("Đăng xuất");

        JPanel p = new JPanel(new GridLayout(3, 1, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(10, 60, 30, 60));
        p.add(btnSP);
        p.add(btnKH);
        p.add(btnOut);

        add(lbl, BorderLayout.NORTH);
        add(p, BorderLayout.CENTER);

        btnSP.addActionListener(e -> new SanPhamForm().setVisible(true));
        btnKH.addActionListener(e -> new KhachHangForm().setVisible(true));
        btnOut.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

        setSize(380, 300);
        setLocationRelativeTo(null);
    }
}
