import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import java.sql.*;
import javax.swing.table.*;
public class rep4 extends JFrame implements ActionListener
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

public rep4()
{
b1=new JButton("Exit");
String hd[]={"SrNo","MemID","PayAmt","PayDate"};
model = new DefaultTableModel(hd, 0);
tb = new JTable(model);

AppTheme.buildReportLayout(this, "Fine Status Report", tb, b1);

try
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
con=DriverManager.getConnection("Jdbc:Odbc:dn2","","");
st=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
rs=st.executeQuery("select * from FineColl");
while(rs.next())
{
 model.addRow(
                   new Object[]{
                         rs.getInt("SrNo")+"", 
                         rs.getInt("MemID")+"",
                         rs.getInt("PayAmt")+"",
	       	 rs.getDate("PayDate")+""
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
