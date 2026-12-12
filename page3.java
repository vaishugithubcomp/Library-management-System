import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class page3 extends JFrame implements ActionListener {
    JLabel l1;
    JMenuBar mb;
    JMenu m1, m2;
    JMenuItem i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11;

    public page3() {
        AppTheme.styleFrame(this, "SVKM College, Dhule — Library Dashboard", 1040, 720, true);
        Container d = getContentPane();
        d.setLayout(new BorderLayout());

        mb = new JMenuBar();
        m1 = new JMenu("Forms");
        m2 = new JMenu("Reports");

        i1 = new JMenuItem("Book Entry");
        i2 = new JMenuItem("Member Entry");
        i3 = new JMenuItem("Book Issue");
        i4 = new JMenuItem("Book Return");
        i5 = new JMenuItem("Fine Collection");
        i6 = new JMenuItem("Lost Book");
        i7 = new JMenuItem("Book List");
        i8 = new JMenuItem("Member List");
        i9 = new JMenuItem("Issued Book");
        i10 = new JMenuItem("Fine Collection");
        i11 = new JMenuItem("Lost Book");

        m1.add(i1);
        m1.add(i2);
        m1.add(i3);
        m1.add(i4);
        m1.add(i5);
        m1.add(i6);

        m2.add(i7);
        m2.add(i8);
        m2.add(i9);
        m2.add(i10);
        m2.add(i11);

        mb.add(m1);
        mb.add(m2);
        AppTheme.styleMenuBar(mb, m1, m2);
        setJMenuBar(mb);

        JMenuItem[] items = { i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11 };
        for (JMenuItem item : items) {
            item.addActionListener(this);
        }

        d.add(AppTheme.createHeaderPanel("SVKM College, Dhule", "Library Management System — Main Dashboard"),
                BorderLayout.NORTH);

        JPanel canvas = AppTheme.createCanvasPanel(new BorderLayout(0, 20), 22, 28);

        // Hero welcome card with college campus thumbnail
        JPanel heroCard = AppTheme.createCardPanel(new BorderLayout(20, 0), 16, 20);
        BufferedImage collegeImg = AppTheme.loadImage("college.jpg.png", "college.jpg");
        AppTheme.ScaledImagePanel thumb = new AppTheme.ScaledImagePanel(collegeImg, true);
        thumb.setPreferredSize(new Dimension(260, 145));
        heroCard.add(thumb, BorderLayout.WEST);

        JPanel heroText = new JPanel();
        heroText.setOpaque(false);
        heroText.setLayout(new BoxLayout(heroText, BoxLayout.Y_AXIS));
        heroText.setBorder(new EmptyBorder(10, 0, 10, 0));

        l1 = new JLabel("Welcome to SVKM Central Library");
        l1.setFont(new Font(AppTheme.FONT_FAMILY, Font.BOLD, 22));
        l1.setForeground(AppTheme.PRIMARY);
        JLabel heroSub = new JLabel(
                "<html>Manage book catalog, member registrations, book issues, returns, fines, lost books, and reports from one place.</html>");
        heroSub.setFont(AppTheme.FONT_INPUT);
        heroSub.setForeground(AppTheme.TEXT_SECONDARY);
        heroSub.setBorder(new EmptyBorder(8, 0, 0, 0));
        heroText.add(l1);
        heroText.add(heroSub);
        heroCard.add(heroText, BorderLayout.CENTER);

        canvas.add(heroCard, BorderLayout.NORTH);

        // Quick-access module cards
        JPanel grid = new JPanel(new GridLayout(1, 2, 20, 0));
        grid.setOpaque(false);

        JPanel formsCard = createModuleCard("Forms & Transactions",
                new String[] { "Book Entry", "Member Entry", "Book Issue", "Book Return", "Fine Collection", "Lost Book" },
                new JMenuItem[] { i1, i2, i3, i4, i5, i6 },
                AppTheme.BTN_PRIMARY, AppTheme.BTN_PRIMARY_HOVER);

        JPanel reportsCard = createModuleCard("Reports & Analytics",
                new String[] { "Book List Report", "Member List Report", "Issued Books Report",
                        "Fine Collection Report", "Lost Books Report" },
                new JMenuItem[] { i7, i8, i9, i10, i11 },
                AppTheme.BTN_INFO, AppTheme.BTN_INFO_HOVER);

        grid.add(formsCard);
        grid.add(reportsCard);
        canvas.add(grid, BorderLayout.CENTER);

        d.add(canvas, BorderLayout.CENTER);
        setVisible(true);
    }

    private JPanel createModuleCard(String title, String[] labels, JMenuItem[] targets, Color bg, Color hover) {
        JPanel card = AppTheme.createCardPanel(new BorderLayout(0, 14), 20, 22);
        JLabel header = new JLabel(title);
        AppTheme.styleSectionLabel(header);
        card.add(header, BorderLayout.NORTH);

        JPanel btnList = new JPanel(new GridLayout(labels.length, 1, 0, 10));
        btnList.setOpaque(false);
        for (int idx = 0; idx < labels.length; idx++) {
            final JMenuItem target = targets[idx];
            JButton btn = new JButton(labels[idx]);
            AppTheme.styleButton(btn, bg, hover);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    openTarget(target);
                }
            });
            btnList.add(btn);
        }
        card.add(btnList, BorderLayout.CENTER);
        return card;
    }

    public void actionPerformed(ActionEvent tt) {
        openTarget(tt.getSource());
    }

    private void openTarget(Object source) {
        if (source == i1)
            new entry();
        else if (source == i2)
            new gui3();
        else if (source == i3)
            new issue();
        else if (source == i4)
            new frame4();
        else if (source == i5)
            new fine();
        else if (source == i6)
            new booklost();
        else if (source == i7)
            new rep1();
        else if (source == i8)
            new rep2();
        else if (source == i9)
            new rep3();
        else if (source == i10)
            new rep4();
        else
            new rep5();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new page3();
            }
        });
    }
}
