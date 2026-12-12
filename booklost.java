import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
public class booklost extends JFrame implements ActionListener
{
ResultSet rs;
Statement st;
Connection con;
JLabel l1,l2,l3,l4,l5;
JTextField t1;
JComboBox c1,c2,c3;
JButton b1,b2;
public booklost()
{
AppTheme.styleFrame(this, "SVKM College, Dhule — Lost Book", 1000, 620, false);
Container d=getContentPane();
d.setLayout(new BorderLayout());

d.add(AppTheme.createHeaderPanel("Lost Book Entry", "Mark an issued book as lost and charge replacement amount to the member"), BorderLayout.NORTH);

l1=new JLabel("Lost Book Details");
AppTheme.styleSectionLabel(l1);

l2=new JLabel("Member ID");
l3=new JLabel("Book ISBN");
l4=new JLabel("Member Name");
l5=new JLabel("Book Amount");
JLabel[] labels = {l2, l3, l4, l5};
for(JLabel lbl : labels) AppTheme.styleLabel(lbl);

t1=new JTextField(20);
AppTheme.styleTextField(t1);

b1=new JButton("Save");
b2=new JButton("Exit");
AppTheme.styleButton(b1, AppTheme.BTN_DANGER, AppTheme.BTN_DANGER_HOVER);
AppTheme.styleButton(b2, AppTheme.BTN_NEUTRAL, AppTheme.BTN_NEUTRAL_HOVER);

c1=new JComboBox();
c2=new JComboBox();
c3=new JComboBox();
AppTheme.styleComboBox(c1);
AppTheme.styleComboBox(c2);
AppTheme.styleComboBox(c3);

	try
	{
		Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
		con= DriverManager.getConnection("Jdbc:odbc:dn2","","");
		st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
		rs = st.executeQuery("select * from member");
		while(rs.next())
		{
		c1.addItem(rs.getInt("MemID")+"");
		c3.addItem(rs.getString("MemName"));
		}
		}catch(Exception ee){System.out.println(ee);}

c1.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent tt){
try
{
c2.removeAllItems();
String str="select * from issret where memid="+Integer.parseInt((String) c1.getSelectedItem())+" and RetDate is null";
		rs = st.executeQuery(str);
		rs.first();
		do
		{
		c2.addItem(rs.getInt("BookISBN")+"");
		}while(rs.next());
		
}catch(Exception eee){}

if(c1.getSelectedIndex() >= 0 && c1.getSelectedIndex() < c3.getItemCount())
c3.setSelectedIndex(c1.getSelectedIndex());
}});


c2.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent tt){
try
{
if(c2.getSelectedItem() != null) {
String str="select * from book where BookISBN="+Integer.parseInt((String) c2.getSelectedItem());
		rs = st.executeQuery(str);
		rs.first();
		t1.setText(rs.getInt("BookPrice")+"");
}
}catch(Exception eee){}
}});

b1.addActionListener(this);
b2.addActionListener(this);

JPanel centerWrap = AppTheme.createCanvasPanel(new GridBagLayout(), 24, 32);
JPanel card = AppTheme.createCardPanel(new GridBagLayout(), 26, 30);

card.add(l1, AppTheme.gbc(0, 0, 4, 1.0, GridBagConstraints.HORIZONTAL));

card.add(l2, AppTheme.gbc(0, 1, 1, 0.0, GridBagConstraints.NONE));
card.add(c1, AppTheme.gbc(1, 1, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l3, AppTheme.gbc(2, 1, 1, 0.0, GridBagConstraints.NONE));
card.add(c2, AppTheme.gbc(3, 1, 1, 0.5, GridBagConstraints.HORIZONTAL));

card.add(l4, AppTheme.gbc(0, 2, 1, 0.0, GridBagConstraints.NONE));
card.add(c3, AppTheme.gbc(1, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l5, AppTheme.gbc(2, 2, 1, 0.0, GridBagConstraints.NONE));
card.add(t1, AppTheme.gbc(3, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));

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
	if(tt.getSource()==b1)
	{
PreparedStatement pst=con.prepareStatement("update book set BookStatus='Lost' where BookISBN=?");
pst.setInt(1,Integer.parseInt((String) c2.getSelectedItem()));
int tt1=pst.executeUpdate();

pst=con.prepareStatement("update member set amt=amt+? where MemId=?");
pst.setInt(1,Integer.parseInt(t1.getText()));
pst.setInt(2,Integer.parseInt((String) c1.getSelectedItem()));
tt1=pst.executeUpdate();

			JOptionPane.showMessageDialog(null,"Book Lost Process Successfully","BOOKENTRY",1);
		}
		else
               if(tt.getSource()==b2)
		{
			dispose();
		}


}catch(Exception ee){System.out.println(ee);}

}
public static void main(String[] args)
{
new booklost();
}
}