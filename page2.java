import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class page2 extends JFrame implements ActionListener {
    JLabel l1, l2, l3;
    JTextField t1;
    JPasswordField p1;
    JButton b1;

    public page2() {
        AppTheme.styleFrame(this, "SVKM College, Dhule — Login", 1000, 700, true);
        Container d = getContentPane();
        d.setLayout(new BorderLayout());

        d.add(AppTheme.createHeaderPanel("SVKM College, Dhule", "Library Management System — Administrator Login"),
                BorderLayout.NORTH);

        JPanel centerWrap = AppTheme.createCanvasPanel(new GridBagLayout(), 30, 30);
        JPanel card = AppTheme.createCardPanel(new GridBagLayout(), 32, 36);
        card.setPreferredSize(new Dimension(440, 340));

        l1 = new JLabel("Staff Login", JLabel.CENTER);
        AppTheme.styleSectionLabel(l1);
        l1.setFont(new Font(AppTheme.FONT_FAMILY, Font.BOLD, 22));

        JLabel sub = new JLabel("Sign in to access library forms and reports", JLabel.CENTER);
        sub.setFont(AppTheme.FONT_HEADER_SUB);
        sub.setForeground(AppTheme.TEXT_SECONDARY);
        sub.setBorder(new EmptyBorder(0, 0, 12, 0));

        l2 = new JLabel("Username");
        l3 = new JLabel("Password");
        AppTheme.styleLabel(l2);
        AppTheme.styleLabel(l3);

        t1 = new JTextField(20);
        p1 = new JPasswordField(20);
        AppTheme.styleTextField(t1);
        AppTheme.styleTextField(p1);

        b1 = new JButton("Login");
        AppTheme.styleButton(b1, AppTheme.BTN_PRIMARY, AppTheme.BTN_PRIMARY_HOVER);
        b1.setPreferredSize(new Dimension(240, 42));
        b1.addActionListener(this);

        GridBagConstraints c;
        c = AppTheme.gbc(0, 0, 2, 1.0, GridBagConstraints.HORIZONTAL);
        c.insets = new Insets(4, 8, 2, 8);
        card.add(l1, c);

        c = AppTheme.gbc(0, 1, 2, 1.0, GridBagConstraints.HORIZONTAL);
        c.insets = new Insets(0, 8, 12, 8);
        card.add(sub, c);

        c = AppTheme.gbc(0, 2, 1, 0.3, GridBagConstraints.NONE);
        card.add(l2, c);
        c = AppTheme.gbc(1, 2, 1, 0.7, GridBagConstraints.HORIZONTAL);
        card.add(t1, c);

        c = AppTheme.gbc(0, 3, 1, 0.3, GridBagConstraints.NONE);
        card.add(l3, c);
        c = AppTheme.gbc(1, 3, 1, 0.7, GridBagConstraints.HORIZONTAL);
        card.add(p1, c);

        c = AppTheme.gbc(0, 4, 2, 1.0, GridBagConstraints.HORIZONTAL);
        c.insets = new Insets(18, 8, 4, 8);
        card.add(b1, c);

        centerWrap.add(card);
        d.add(centerWrap, BorderLayout.CENTER);

        getRootPane().setDefaultButton(b1);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent tt) {
        if (t1.getText().equals("Admin") && new String(p1.getPassword()).equals("Library")) {
            new page3();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "InCorrect UserName or Password", "MyLibrary",
                    JOptionPane.ERROR_MESSAGE);
            t1.setText("");
            p1.setText("");
            t1.requestFocusInWindow();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new page2();
            }
        });
    }
}
