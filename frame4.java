import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;
public class frame4 extends JFrame implements ActionListener
{
JLabel l1,l2,l3,l4,l5,l6,l7,l8;
JTextField t1,t3,t4,t5,t6,t7,t8;
JButton b1,b2,b3;
ResultSet rs;
Statement st=null;
Connection con=null;
int sno=0;
public frame4()
{
AppTheme.styleFrame(this, "SVKM College, Dhule — Book Return", 1000, 660, false);
Container d=getContentPane();
d.setLayout(new BorderLayout());

d.add(AppTheme.createHeaderPanel("Book Return", "Look up an issued book by ISBN, calculate any overdue fine, and record return"), BorderLayout.NORTH);

l1=new JLabel("Return Details");
AppTheme.styleSectionLabel(l1);

l2=new JLabel("Book ISBN");
l3=new JLabel("Member ID");
l4=new JLabel("Member Name");
l5=new JLabel("Book Title");
l6=new JLabel("Issue Date");
l7=new JLabel("Return Date");
l8=new JLabel("Fine Amount");
JLabel[] labels = {l2, l3, l4, l5, l6, l7, l8};
for(JLabel lbl : labels) AppTheme.styleLabel(lbl);

t1=new JTextField(20);
t3=new JTextField(20);
t4=new JTextField(20);
t5=new JTextField(20);
t6=new JTextField(20);
t7=new JTextField(20);
t8=new JTextField(20);
JTextField[] fields = {t1, t3, t4, t5, t6, t7, t8};
for(JTextField tf : fields) AppTheme.styleTextField(tf);

b1=new JButton("Save");
b2=new JButton("Exit");
b3=new JButton("Find");
b3.setToolTipText("Look up issued book by ISBN");

AppTheme.styleButton(b1, AppTheme.BTN_SUCCESS, AppTheme.BTN_SUCCESS_HOVER);
AppTheme.styleButton(b2, AppTheme.BTN_NEUTRAL, AppTheme.BTN_NEUTRAL_HOVER);
AppTheme.styleButton(b3, AppTheme.BTN_PRIMARY, AppTheme.BTN_PRIMARY_HOVER);

try
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
con=DriverManager.getConnection("Jdbc:Odbc:dn2","","");
st=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
}catch(Exception ee){}

b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);

JPanel centerWrap = AppTheme.createCanvasPanel(new GridBagLayout(), 24, 32);
JPanel card = AppTheme.createCardPanel(new GridBagLayout(), 26, 30);

card.add(l1, AppTheme.gbc(0, 0, 4, 1.0, GridBagConstraints.HORIZONTAL));

card.add(l2, AppTheme.gbc(0, 1, 1, 0.0, GridBagConstraints.NONE));
card.add(t1, AppTheme.gbc(1, 1, 1, 0.5, GridBagConstraints.HORIZONTAL));
b3.setPreferredSize(new Dimension(120, 38));
card.add(b3, AppTheme.gbc(2, 1, 1, 0.0, GridBagConstraints.NONE));

card.add(l3, AppTheme.gbc(0, 2, 1, 0.0, GridBagConstraints.NONE));
card.add(t3, AppTheme.gbc(1, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l4, AppTheme.gbc(2, 2, 1, 0.0, GridBagConstraints.NONE));
card.add(t4, AppTheme.gbc(3, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));

card.add(l5, AppTheme.gbc(0, 3, 1, 0.0, GridBagConstraints.NONE));
card.add(t5, AppTheme.gbc(1, 3, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l6, AppTheme.gbc(2, 3, 1, 0.0, GridBagConstraints.NONE));
card.add(t6, AppTheme.gbc(3, 3, 1, 0.5, GridBagConstraints.HORIZONTAL));

card.add(l7, AppTheme.gbc(0, 4, 1, 0.0, GridBagConstraints.NONE));
card.add(t7, AppTheme.gbc(1, 4, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l8, AppTheme.gbc(2, 4, 1, 0.0, GridBagConstraints.NONE));
card.add(t8, AppTheme.gbc(3, 4, 1, 0.5, GridBagConstraints.HORIZONTAL));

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
public void actionPerformed(ActionEvent tt)
{
try
{
if(tt.getSource()==b3)
{
String str1="select * from issret where RetDate is null and BookISBN="+Integer.parseInt(t1.getText());
rs=st.executeQuery(str1);
rs.first();
t3.setText(rs.getInt("MemId")+"");
t6.setText(rs.getDate("IssDate")+"");
sno=rs.getInt("IssueNo");
GregorianCalendar gg=new GregorianCalendar();
t7.setText(gg.get(Calendar.YEAR)+"-"+(gg.get(Calendar.MONTH)+1)+"-"+gg.get(Calendar.DAY_OF_MONTH));

String xx=t6.getText().trim();

//java.util.Date d1 = new java.util.GregorianCalendar(,xx.substring(xx.indexOf('-')+1,,23,59).getTime();
int yr=Integer.parseInt(xx.substring(0,xx.indexOf('-')));
int mn=Integer.parseInt(xx.substring(xx.indexOf('-')+1,xx.lastIndexOf('-')));
mn--;
int da=Integer.parseInt(xx.substring(xx.lastIndexOf('-')+1));
java.util.Date d1 = new GregorianCalendar(yr, mn, da, 23, 59).getTime();
    /** Today's date */
    java.util.Date today = new java.util.Date();

    // Get msec from each, and subtract.
    long diff = today.getTime() - d1.getTime();
int days=(int)(diff / (1000 * 60 * 60 * 24));
float fine=0;
if(days>7)
fine=(days-7)*1.50f;
t8.setText(fine+"");
str1="select * from member where MemId="+Integer.parseInt(t3.getText());
rs=st.executeQuery(str1);
rs.first();
t4.setText(rs.getString("MemName")+"");

str1="select * from book where BookIsbn="+Integer.parseInt(t1.getText());
rs=st.executeQuery(str1);
rs.first();
t5.setText(rs.getString("Title")+"");

}
else
if(tt.getSource()==b1)
{
String sss1="select * from issret where IssueNo="+sno;
rs=st.executeQuery(sss1);
rs.first();
java.sql.Date dt1=java.sql.Date.valueOf(t7.getText());
rs.updateDate("RetDate",dt1);
rs.updateFloat("FineAmt",Float.parseFloat(t8.getText()));
rs.updateRow();

PreparedStatement pst=con.prepareStatement("update member set amt=amt+? where MemId=?");
pst.setFloat(1,Float.parseFloat(t8.getText()));
pst.setInt(2,Integer.parseInt(t3.getText()));
int yy=pst.executeUpdate();

PreparedStatement pst1=con.prepareStatement("update book set Bookstatus='Library' where BookIsbn=?");
pst1.setInt(1,Integer.parseInt(t1.getText()));
yy=pst1.executeUpdate();

}
else
dispose();
}catch(Exception ee){}

}
public static void main(String[] args)
{
new frame4();
}
}