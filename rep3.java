import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import java.sql.*;
import javax.swing.table.*;
public class rep3 extends JFrame implements ActionListener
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

public rep3()
{
b1=new JButton("Exit");
String hd[]={"BookISBN","BookTitle","Author","Publication","Subject","Price","Pur.Date"};
model = new DefaultTableModel(hd, 0);
tb = new JTable(model);

AppTheme.buildReportLayout(this, "Book Issue Report", tb, b1);

try
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
con=DriverManager.getConnection("Jdbc:Odbc:dn2","","");
st=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
rs=st.executeQuery("select * from Book where bookstatus='Issue'");
while(rs.next())
{
 model.addRow(
                   new Object[]{
                         rs.getInt("BookISBN")+"", 
                         rs.getString("Title")+"",
                         rs.getString("Author")+"",
	       	 rs.getString("Publication")+"",
		 rs.getString("BookSub")+"",
		 rs.getInt("BookPrice")+"",
		 rs.getDate("BookPDate")+""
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
