package gui;

import dao.TaiKhoanDAO;
import java.awt.*;
import javax.swing.*;

/** Form 1: Đăng nhập. Chạy class này để khởi động chương trình. */
public class LoginForm extends JFrame {
    private final JTextField txtUser = new JTextField(15);
    private final JPasswordField txtPass = new JPasswordField(15);

    public LoginForm() {
        super("Đăng nhập - Quản lý bán giày dép");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel form = new JPanel(new GridBagLayout());
        UI.addRow(form, 0, "Tên đăng nhập:", txtUser);
        UI.addRow(form, 1, "Mật khẩu:", txtPass);

        JButton btnLogin = new JButton("Đăng nhập");
        JButton btnExit = new JButton("Thoát");
        JPanel bottom = new JPanel();
        bottom.add(btnLogin);
        bottom.add(btnExit);

        JLabel title = new JLabel("ĐĂNG NHẬP HỆ THỐNG", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        title.setBorder(BorderFactory.createEmptyBorder(12, 0, 6, 0));

        add(title, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> dangNhap());
        btnExit.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(btnLogin);

        pack();
        setSize(360, 230);
        setLocationRelativeTo(null);
    }

    private void dangNhap() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPass.getPassword());
        if (user.isEmpty() || pass.isEmpty()) {
            UI.tb(this, "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu.");
            return;
        }
        try {
            String vaiTro = new TaiKhoanDAO().dangNhap(user, pass);
            if (vaiTro == null) {
                UI.tb(this, "Sai tên đăng nhập hoặc mật khẩu.");
                return;
            }
            new MainForm(user, vaiTro).setVisible(true);
            dispose();
        } catch (Exception ex) {
            UI.loi(this, ex);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
