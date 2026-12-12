import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import java.sql.*;
import javax.swing.table.*;
public class rep2 extends JFrame implements ActionListener
{
JLabel l1,l2;
JPanel p1,p2;
JButton b1;
JTable tb;
ResultSet rs;
Statement st=null;
Connection con=null;
int r=0;
DefaultTableModel model=null;

public rep2()
{
b1=new JButton("Exit");
String hd[]={"MemberId","Member Name","Type","MobileNo","EmailId","Dept.","Address","Amount"};
model = new DefaultTableModel(hd, 0);
tb = new JTable(model);

AppTheme.buildReportLayout(this, "Member List Report", tb, b1);

try
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
con=DriverManager.getConnection("Jdbc:Odbc:dn2","","");
st=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
rs=st.executeQuery("select * from member");
while(rs.next())
{
 model.addRow(
                   new Object[]{
                         rs.getInt("MemID")+"", 
                         rs.getString("MemName")+"",
                         rs.getString("MemType")+"",
	       	 rs.getString("MemMob")+"",
		 rs.getString("MemEmail")+"",
		 rs.getString("MemDepB")+"",
		 rs.getString("MemAddr")+"",
		rs.getInt("Amt")+""
	                  }
              		);
}
}catch(Exception eee){}

b1.addActionListener(this);
setVisible(true);
}
public void actionPerformed(ActionEvent tt){
dispose();
}
}
