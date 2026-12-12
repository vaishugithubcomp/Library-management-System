import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
public class gui2 extends JFrame 
{
       
       JLabel l1,l2,l3,l4,l5,l6,l7;
       JTextField t1,t2,t3,t4;
       JButton b1,b2;
       JComboBox c1,c2;

public gui2()
{
AppTheme.styleFrame(this, "SVKM College, Dhule — Fine Entry Form", 1000, 640, false);
Container d=getContentPane(); 
d.setLayout(new BorderLayout());

d.add(AppTheme.createHeaderPanel("Fine Entry Form", "Record fine payments"), BorderLayout.NORTH);

l1= new JLabel("Fine Payment Details");
AppTheme.styleSectionLabel(l1);

l2= new JLabel("Sr. No");
l3= new JLabel("Member ID");
l4= new JLabel("Fine Amount");
l5= new JLabel("Member Name");
l6= new JLabel("Pay Amount");
l7= new JLabel("Pay Date");
JLabel[] labels = {l2, l3, l4, l5, l6, l7};
for(JLabel lbl : labels) AppTheme.styleLabel(lbl);

t1=new JTextField(20);
t2=new JTextField(20);
t3=new JTextField(20);
t4=new JTextField(20);
JTextField[] fields = {t1, t2, t3, t4};
for(JTextField tf : fields) AppTheme.styleTextField(tf);

b1=new JButton("Save");
b2=new JButton("Exit");
AppTheme.styleButton(b1, AppTheme.BTN_SUCCESS, AppTheme.BTN_SUCCESS_HOVER);
AppTheme.styleButton(b2, AppTheme.BTN_NEUTRAL, AppTheme.BTN_NEUTRAL_HOVER);

c1=new JComboBox();
c2=new JComboBox();
AppTheme.styleComboBox(c1);
AppTheme.styleComboBox(c2);

JPanel centerWrap = AppTheme.createCanvasPanel(new GridBagLayout(), 24, 32);
JPanel card = AppTheme.createCardPanel(new GridBagLayout(), 26, 30);

card.add(l1, AppTheme.gbc(0, 0, 4, 1.0, GridBagConstraints.HORIZONTAL));

card.add(l2, AppTheme.gbc(0, 1, 1, 0.0, GridBagConstraints.NONE));
card.add(t1, AppTheme.gbc(1, 1, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l3, AppTheme.gbc(2, 1, 1, 0.0, GridBagConstraints.NONE));
card.add(c1, AppTheme.gbc(3, 1, 1, 0.5, GridBagConstraints.HORIZONTAL));

card.add(l4, AppTheme.gbc(0, 2, 1, 0.0, GridBagConstraints.NONE));
card.add(t2, AppTheme.gbc(1, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l5, AppTheme.gbc(2, 2, 1, 0.0, GridBagConstraints.NONE));
card.add(c2, AppTheme.gbc(3, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));

card.add(l6, AppTheme.gbc(0, 3, 1, 0.0, GridBagConstraints.NONE));
card.add(t3, AppTheme.gbc(1, 3, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l7, AppTheme.gbc(2, 3, 1, 0.0, GridBagConstraints.NONE));
card.add(t4, AppTheme.gbc(3, 3, 1, 0.5, GridBagConstraints.HORIZONTAL));

GridBagConstraints cardWrapGbc = new GridBagConstraints();
cardWrapGbc.weightx = 1.0;
cardWrapGbc.fill = GridBagConstraints.HORIZONTAL;
centerWrap.add(card, cardWrapGbc);
d.add(centerWrap, BorderLayout.CENTER);

JPanel footer = AppTheme.createFooterBar(FlowLayout.CENTER, 16);
b1.setPreferredSize(new Dimension(150, 42));
b2.setPreferredSize(new Dimension(150, 42));
footer.add(b1);
footer.add(b2);
d.add(footer, BorderLayout.SOUTH);

setVisible(true);
}
public static void main(String[] args)
{
new gui2();
}
}




























	





