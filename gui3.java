import java.sql.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class gui3 extends JFrame implements ActionListener
{
JLabel l1,l2,l3,l4,l5,l6,l7,l8;
JTextField t1,t2,t3,t4,t5;
JRadioButton r1,r2;
JButton b1,b2,b3,b4,b5,b6;
JComboBox c1;
Connection con;
Statement st;
ResultSet rs;
public gui3()
{
AppTheme.styleFrame(this, "SVKM College, Dhule — Member Entry", 1040, 680, false);
Container d=getContentPane();
d.setLayout(new BorderLayout());

d.add(AppTheme.createHeaderPanel("Member Entry", "Register, search, update, or remove library members"), BorderLayout.NORTH);

l1=new JLabel("Member Details");
AppTheme.styleSectionLabel(l1);

l2=new JLabel("Member ID");
l3=new JLabel("Member Name");
l4=new JLabel("Member Type");
l5=new JLabel("Member Email");
l6=new JLabel("Member Phone");
l7=new JLabel("Dept / Branch");
l8=new JLabel("Address");
JLabel[] labels = {l2, l3, l4, l5, l6, l7, l8};
for(JLabel lbl : labels) AppTheme.styleLabel(lbl);

t1=new JTextField(20);
t2=new JTextField(20);
t3=new JTextField(20);
t4=new JTextField(20);
t5=new JTextField(20);
JTextField[] fields = {t1, t2, t3, t4, t5};
for(JTextField tf : fields) AppTheme.styleTextField(tf);

r1=new JRadioButton("Staff");
r2=new JRadioButton("Stud");
AppTheme.styleRadioButton(r1);
AppTheme.styleRadioButton(r2);

String x[]={"Select","Civil","Computer","EandTC","Elex","Mech"};
c1= new JComboBox(x);
AppTheme.styleComboBox(c1);

ButtonGroup bg=new ButtonGroup();
bg.add(r1);
bg.add(r2);

b1=new JButton("Add");
b2=new JButton("Save");
b3=new JButton("Update");
b4=new JButton("Delete");
b5=new JButton("Search");
b6=new JButton("Exit");

AppTheme.styleButton(b1, AppTheme.BTN_PRIMARY, AppTheme.BTN_PRIMARY_HOVER);
AppTheme.styleButton(b2, AppTheme.BTN_SUCCESS, AppTheme.BTN_SUCCESS_HOVER);
AppTheme.styleButton(b3, AppTheme.BTN_INFO, AppTheme.BTN_INFO_HOVER);
AppTheme.styleButton(b4, AppTheme.BTN_DANGER, AppTheme.BTN_DANGER_HOVER);
AppTheme.styleButton(b5, AppTheme.BTN_WARN, AppTheme.BTN_WARN_HOVER);
AppTheme.styleButton(b6, AppTheme.BTN_NEUTRAL, AppTheme.BTN_NEUTRAL_HOVER);

b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);
b4.addActionListener(this);
b5.addActionListener(this);
b6.addActionListener(this);

try
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
con=DriverManager.getConnection("Jdbc:Odbc:dn2","","");
st=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
rs=st.executeQuery("Select * from member");
}catch(Exception ee){System.out.println(ee);}

JPanel centerWrap = AppTheme.createCanvasPanel(new GridBagLayout(), 24, 32);
JPanel card = AppTheme.createCardPanel(new GridBagLayout(), 26, 30);

card.add(l1, AppTheme.gbc(0, 0, 4, 1.0, GridBagConstraints.HORIZONTAL));

card.add(l2, AppTheme.gbc(0, 1, 1, 0.0, GridBagConstraints.NONE));
card.add(t1, AppTheme.gbc(1, 1, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l3, AppTheme.gbc(2, 1, 1, 0.0, GridBagConstraints.NONE));
card.add(t2, AppTheme.gbc(3, 1, 1, 0.5, GridBagConstraints.HORIZONTAL));

JPanel radioGroup = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
radioGroup.setOpaque(false);
radioGroup.add(r1);
radioGroup.add(r2);

card.add(l4, AppTheme.gbc(0, 2, 1, 0.0, GridBagConstraints.NONE));
card.add(radioGroup, AppTheme.gbc(1, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l5, AppTheme.gbc(2, 2, 1, 0.0, GridBagConstraints.NONE));
card.add(t3, AppTheme.gbc(3, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));

card.add(l6, AppTheme.gbc(0, 3, 1, 0.0, GridBagConstraints.NONE));
card.add(t4, AppTheme.gbc(1, 3, 1, 0.5, GridBagConstraints.HORIZONTAL));
card.add(l7, AppTheme.gbc(2, 3, 1, 0.0, GridBagConstraints.NONE));
card.add(c1, AppTheme.gbc(3, 3, 1, 0.5, GridBagConstraints.HORIZONTAL));

card.add(l8, AppTheme.gbc(0, 4, 1, 0.0, GridBagConstraints.NONE));
card.add(t5, AppTheme.gbc(1, 4, 3, 1.0, GridBagConstraints.HORIZONTAL));

GridBagConstraints cardWrapGbc = new GridBagConstraints();
cardWrapGbc.weightx = 1.0;
cardWrapGbc.fill = GridBagConstraints.HORIZONTAL;
centerWrap.add(card, cardWrapGbc);
d.add(centerWrap, BorderLayout.CENTER);

JPanel footer = AppTheme.createFooterBar(FlowLayout.CENTER, 12);
JButton[] btns = {b1, b2, b3, b4, b5, b6};
for(JButton btn : btns) {
	btn.setPreferredSize(new Dimension(115, 40));
	footer.add(btn);
}
d.add(footer, BorderLayout.SOUTH);

setVisible(true);
}
public void actionPerformed(ActionEvent tt)
{
try
{
if (tt.getSource()==b1)
{
t1.setText("");
t2.setText("");
t3.setText("");
t4.setText("");
t5.setText("");
}
else 
if(tt.getSource()==b2)
{
rs.moveToInsertRow();
rs.updateInt("MemID",Integer.parseInt(t1.getText()));
rs.updateString("MemName",t2.getText().trim());
if(r1.isSelected()==true)
rs.updateString("MemType","Staff");
else
rs.updateString("MemType","Stud");
rs.updateString("MemMob",t4.getText().trim());
rs.updateString("MemEmail",t3.getText().trim());
rs.updateString("MemAddr",t5.getText().trim());
rs.updateString("MemDepB",(String) c1.getSelectedItem());
rs.updateInt("Amt",0);
rs.insertRow();
JOptionPane.showMessageDialog(null,"Saved","MyProj",2);
}
else
if(tt.getSource()==b3)
{
rs.updateInt("MemID",Integer.parseInt(t1.getText()));
rs.updateString("MemName",t2.getText().trim());
if(r1.isSelected()==true)
rs.updateString("MemType","Staff");
else
rs.updateString("MemType","Stud");
rs.updateString("Memmob",t4.getText().trim());
rs.updateString("MemEmail",t3.getText().trim());
rs.updateString("MemAddr",t5.getText().trim());
rs.updateString("MemDepB",(String) c1.getSelectedItem());
rs.updateRow();
JOptionPane.showMessageDialog(null,"Updated","MyProj",1);
}
else 
if(tt.getSource()==b4)
{
rs.deleteRow();
JOptionPane.showMessageDialog(null,"Deleted","MyProj",3);
}
else
if(tt.getSource()==b5)
{
int xx=Integer.parseInt(JOptionPane.showInputDialog("MEMBER ID"));
boolean flag=false;
try
{
rs.first();
do
{
if(rs.getInt("MEMID")==xx)
{
flag=true;
t1.setText(xx+"");
t2.setText(rs.getString("MemName"));
if(rs.getString("MemType").equals("Staff"))
r1.setSelected(true);
else
r2.setSelected(true);
t4.setText(rs.getString("MemMob"));
t3.setText(rs.getString("MemEmail"));
c1.setSelectedItem((String) rs.getString("MemDepB"));
t5.setText(rs.getString("MemAddr"));
break;
}
}while(rs.next());
}catch(Exception eeee){}
if(flag==false)
JOptionPane.showMessageDialog(this,"Record Not Exist","MyProj",0);
}
else
if(tt.getSource()==b6)
dispose();
}catch(Exception ee){System.out.println(ee);}
}
public static void main(String[] args)
{
new gui3();
}
}