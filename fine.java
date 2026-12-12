import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import java.util.*;
public class fine extends JFrame implements ActionListener 
{
       ResultSet rs;
	Statement st;
	Connection con;
	
       JLabel l1,l2,l3,l4,l5,l6,l7;
       JTextField t1,t2,t3,t4;
       JButton b1,b2;
       JComboBox c1,c2;

public fine()
{
AppTheme.styleFrame(this, "SVKM College, Dhule — Fine Collection", 1000, 640, false);
Container d=getContentPane(); 
d.setLayout(new BorderLayout());

d.add(AppTheme.createHeaderPanel("Fine Collection", "Record fine payments and update member balance"), BorderLayout.NORTH);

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

	try
	{
		Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
		con= DriverManager.getConnection("Jdbc:odbc:dn2","","");
		st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
		rs = st.executeQuery("select * from member");
		while(rs.next())
		{
		c1.addItem(rs.getInt("MemID")+"");
		c2.addItem(rs.getString("MemName"));
		}
		int x=0;
		rs=st.executeQuery("select * from finecoll");
		try
		{
		rs.first();
			do
			{
			int y=rs.getInt("SrNo");
			if(y>x)
			x=y;
			}while(rs.next());
		}catch(Exception ee){}
			x++;
			t1.setText(x+"");				
			GregorianCalendar gc=new GregorianCalendar();
			String xxx=gc.get(Calendar.YEAR)+"-"+(gc.get(Calendar.MONTH)+1)+"-"+gc.get(Calendar.DAY_OF_MONTH);
			t4.setText(xxx);
	}catch(Exception ee){System.out.println(ee);}

c1.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent tt){
try
{
String str="select * from member where memid="+Integer.parseInt((String) c1.getSelectedItem());
		rs = st.executeQuery(str);
		rs.first();
		t2.setText(rs.getInt("Amt")+"");

}catch(Exception eee){}

if(c1.getSelectedIndex() >= 0 && c1.getSelectedIndex() < c2.getItemCount())
c2.setSelectedIndex(c1.getSelectedIndex());
}});

b1.addActionListener(this);
b2.addActionListener(this);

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
public void actionPerformed(ActionEvent tt){
	try
	{
	if(tt.getSource()==b1)
	{
			rs=st.executeQuery("select * from finecoll");
                        rs.moveToInsertRow();
			rs.updateInt("SrNo",Integer.parseInt(t1.getText()));
                       rs.updateInt("MemId",Integer.parseInt((String) c1.getSelectedItem()));
			rs.updateInt("PayAmt",Integer.parseInt(t3.getText()));			
			java.sql.Date dt= java.sql.Date.valueOf(t4.getText());
			rs.updateDate("PayDate",dt);
			rs.insertRow();
PreparedStatement pst=con.prepareStatement("update member set Amt=Amt-? where MemID=?");
pst.setInt(1,Integer.parseInt(t3.getText()));
pst.setInt(2,Integer.parseInt((String) c1.getSelectedItem()));
int tt1=pst.executeUpdate();
			JOptionPane.showMessageDialog(null,"Fine Collected","BOOKENTRY",1);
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
new fine();
}
}




























	





