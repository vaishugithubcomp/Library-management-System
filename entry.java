import java.awt.*;
import java.awt.event.*;
import  java.sql.*;
import javax.swing.*;
public class entry extends JFrame implements ActionListener
{
	ResultSet rs;
	Statement st;
	Connection con;
	JLabel l1,l2,l3,l4,l5,l6,l7,l8;
	JTextField t1,t2,t3,t4,t5,t6,t7;
	JButton b1,b2,b3,b4,b5,b6;
public entry()
{
	AppTheme.styleFrame(this, "SVKM College, Dhule — Book Entry", 1000, 680, false);
	Container d = getContentPane();
	d.setLayout(new BorderLayout());

	d.add(AppTheme.createHeaderPanel("Book Entry Form", "Add, search, update, or remove library books"), BorderLayout.NORTH);

	l1=new JLabel("Book Details");
	AppTheme.styleSectionLabel(l1);

	l2=new JLabel("Book ISBN");
	l3=new JLabel("Book Title");
	l4=new JLabel("Author");
	l5=new JLabel("Publication");
	l6=new JLabel("Book Subject");
	l7=new JLabel("Book Price");
	l8=new JLabel("Purchase Date (YYYY-MM-DD)");
	JLabel[] labels = {l2, l3, l4, l5, l6, l7, l8};
	for(JLabel lbl : labels) AppTheme.styleLabel(lbl);

	t1=new JTextField(20);
	t2=new JTextField(20);
	t3=new JTextField(20);
	t4=new JTextField(20);
	t5=new JTextField(20);
	t6=new JTextField(20);
	t7=new JTextField(20);
	JTextField[] fields = {t1, t2, t3, t4, t5, t6, t7};
	for(JTextField tf : fields) AppTheme.styleTextField(tf);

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
		con= DriverManager.getConnection("Jdbc:odbc:dn2","","");
		st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
		rs = st.executeQuery("select * from Book");
	}catch(Exception ee){System.out.println(ee);}

	JPanel centerWrap = AppTheme.createCanvasPanel(new GridBagLayout(), 24, 32);
	JPanel card = AppTheme.createCardPanel(new GridBagLayout(), 26, 30);

	card.add(l1, AppTheme.gbc(0, 0, 4, 1.0, GridBagConstraints.HORIZONTAL));

	card.add(l2, AppTheme.gbc(0, 1, 1, 0.0, GridBagConstraints.NONE));
	card.add(t1, AppTheme.gbc(1, 1, 1, 0.5, GridBagConstraints.HORIZONTAL));
	card.add(l3, AppTheme.gbc(2, 1, 1, 0.0, GridBagConstraints.NONE));
	card.add(t2, AppTheme.gbc(3, 1, 1, 0.5, GridBagConstraints.HORIZONTAL));

	card.add(l4, AppTheme.gbc(0, 2, 1, 0.0, GridBagConstraints.NONE));
	card.add(t3, AppTheme.gbc(1, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));
	card.add(l5, AppTheme.gbc(2, 2, 1, 0.0, GridBagConstraints.NONE));
	card.add(t4, AppTheme.gbc(3, 2, 1, 0.5, GridBagConstraints.HORIZONTAL));

	card.add(l6, AppTheme.gbc(0, 3, 1, 0.0, GridBagConstraints.NONE));
	card.add(t5, AppTheme.gbc(1, 3, 1, 0.5, GridBagConstraints.HORIZONTAL));
	card.add(l7, AppTheme.gbc(2, 3, 1, 0.0, GridBagConstraints.NONE));
	card.add(t6, AppTheme.gbc(3, 3, 1, 0.5, GridBagConstraints.HORIZONTAL));

	card.add(l8, AppTheme.gbc(0, 4, 1, 0.0, GridBagConstraints.NONE));
	card.add(t7, AppTheme.gbc(1, 4, 1, 0.5, GridBagConstraints.HORIZONTAL));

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
	 	if(tt.getSource()==b1)
		{
			t1.setText("");
			t2.setText("");
			t3.setText("");
			t4.setText("");
			t5.setText("");
			t6.setText("");
			t7.setText("");
		}
		else
		
		if(tt.getSource()==b2)
		{
			rs.moveToInsertRow();
			rs.updateInt("BookISBN",Integer.parseInt(t1.getText()));
			rs.updateString("Title",t2.getText().trim());
			rs.updateString("Author",t3.getText().trim());
			rs.updateString("Publication",t4.getText().trim());
			rs.updateString("BookSub",t5.getText().trim());
			rs.updateDouble("BookPrice",Double.parseDouble(t6.getText()));
			java.sql.Date dt= java.sql.Date.valueOf(t7.getText());
			rs.updateDate("BookPDate",dt);
			rs.updateString("BookStatus","Library");
			rs.insertRow();
			JOptionPane.showMessageDialog(null,"Entry saved","BOOKENTRY",1);
		}
		else

		if(tt.getSource()==b3)
		{
			rs.updateInt("BookISBN",Integer.parseInt(t1.getText()));
			rs.updateString("Title",t2.getText().trim());
			rs.updateString("Author",t3.getText().trim());
			rs.updateString("Publication",t4.getText().trim());
			rs.updateString("BookSub",t5.getText().trim());
			rs.updateDouble("BookPrice",Double.parseDouble(t6.getText()));
			java.sql.Date dt= java.sql.Date.valueOf(t7.getText());
			rs.updateDate("BookPDate",dt);

			JOptionPane.showMessageDialog(null," Entry Updated ","BOOKENTRY",2);

		}
		else
		
		if(tt.getSource()==b4)
		{
			rs.deleteRow();
			JOptionPane.showMessageDialog(null," Entry Deleted ","BOOKENTRY",1);
		}
	
		if(tt.getSource()==b5)
		{
			int xx=Integer.parseInt(JOptionPane.showInputDialog("enter ISBN Number"));

			boolean flag= false;
			try
			{
				rs.first();
				do
				{
					if(rs.getInt("BookISBN")==xx)
					{
						flag=true;
						t1.setText(xx+"");
						t2.setText(rs.getString("Title"));
						t3.setText(rs.getString("Author"));
						t4.setText(rs.getString("Publication"));
						t5.setText(rs.getString("BookSub"));
						t6.setText(rs.getDouble("BookPrice")+"");
						t7.setText(rs.getDate("BookPDate")+"");
						break;
					}
				}while(rs.next());
			}catch(Exception eeee){}
			
			if(flag == false)
			JOptionPane.showMessageDialog(this,"Record not Exist","BOOKENTRY",0);
		}
		else

		if(tt.getSource()==b6)
		{
			dispose();
		}
	
	}catch(Exception ee){System.out.println(ee);}
}

public static void main(String[] args)
{
new entry();
}
}
