import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class page1 extends JFrame implements ActionListener {
    JLabel l1, l2;
    JButton b1;
    JPanel p1;

    public page1() {
        AppTheme.styleFrame(this, "SVKM College, Dhule — Library Management System", 1000, 700, true);
        Container d = getContentPane();
        d.setLayout(new BorderLayout());

        d.add(AppTheme.createHeaderPanel("SVKM College, Dhule", "Library Management System"), BorderLayout.NORTH);

        JPanel centerWrap = AppTheme.createCanvasPanel(new BorderLayout(), 24, 32);
        BufferedImage collegeImg = AppTheme.loadImage("college.jpg.png", "college.jpg");
        AppTheme.ScaledImagePanel imagePanel = new AppTheme.ScaledImagePanel(collegeImg, true);
        centerWrap.add(imagePanel, BorderLayout.CENTER);
        d.add(centerWrap, BorderLayout.CENTER);

        p1 = AppTheme.createFooterBar(FlowLayout.RIGHT, 20);
        p1.setBorder(BorderFactory.createCompoundBorder(p1.getBorder(), new EmptyBorder(0, 16, 0, 20)));

        l1 = new JLabel("SVKM Central Library Portal");
        l1.setFont(AppTheme.FONT_HEADER_SUB);
        l1.setForeground(AppTheme.TEXT_SECONDARY);

        b1 = new JButton("Login");
        AppTheme.styleButton(b1, AppTheme.BTN_PRIMARY, AppTheme.BTN_PRIMARY_HOVER);
        b1.setPreferredSize(new Dimension(150, 42));
        b1.addActionListener(this);

        p1.add(l1);
        p1.add(b1);
        d.add(p1, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(b1);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent tt) {
        new page2();
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new page1();
            }
        });
    }
}
