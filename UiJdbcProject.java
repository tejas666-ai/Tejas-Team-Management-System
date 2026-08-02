import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.sql.*;
public class UiJdbcProject extends JFrame implements ActionListener
{
	//GUI Components
			JTextField tfName,tfAge,tfGender,tfCourse,
			tfYear,tfEmail,tfPhone,tfAddress,tfGpa;
			
			JButton btnInsert,btnFetch,btnUpdate,
			btnDelete,btnOrderBY,btnDeleteAll;
			
			JTable table;
			DefaultTableModel model;
			
			JTextField tfSearch1,tfSearch2;
			JComboBox<String> cbSearchType;
			JButton btnSearch;
			
			//JDBC
			Connection con;
			Statement st;
			ResultSet rs;
			
			UiJdbcProject()
			{
				setTitle("Tejas Teams Management System");
				setSize(1200,600);
				setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				setLayout(new BorderLayout());
				
				//top panel 
				JPanel formPanel = new JPanel(new GridLayout(10,2,5,5));
				
				formPanel.add(new JLabel("Name :"));
				tfName=new JTextField();
				formPanel.add(tfName);
				
				formPanel.add(new JLabel("Age :"));
				tfAge=new JTextField();
				formPanel.add(tfAge);
				
				formPanel.add(new JLabel("Gender :"));
				tfGender=new JTextField();
				formPanel.add(tfGender);
				
				formPanel.add(new JLabel("Course :"));
				tfCourse=new JTextField();
				formPanel.add(tfCourse);
				
				formPanel.add(new JLabel("Year :"));
				tfYear=new JTextField();
				formPanel.add(tfYear);
				
				formPanel.add(new JLabel("Email :"));
				tfEmail=new JTextField();
				formPanel.add(tfEmail);
				
				formPanel.add(new JLabel("Phone :"));
				tfPhone=new JTextField();
				formPanel.add(tfPhone);
				
				formPanel.add(new JLabel("Address :"));
				tfAddress=new JTextField();
				formPanel.add(tfAddress);
				
				formPanel.add(new JLabel("GPA :"));
				tfGpa=new JTextField();
				formPanel.add(tfGpa);
				
				//buttons 
				btnInsert= new JButton("Insert");
				btnFetch= new JButton("Fetch");
				btnUpdate= new JButton("Update");
				btnDelete= new JButton("Delete");
				btnOrderBY= new JButton("Order By GPA");
				btnDeleteAll=new JButton("Delete Table");
				
				JPanel btnPanel= new JPanel();
				btnPanel.add(btnInsert);
				btnPanel.add(btnFetch);
				btnPanel.add(btnUpdate);
				btnPanel.add(btnDelete);
				btnPanel.add(btnOrderBY);
				btnPanel.add(btnDeleteAll);
				
				//combo box
				cbSearchType=new JComboBox<>(new 
						String[] {"WHERE GPA >","LIKE Name","BETWEEN GPA"});
				tfSearch1=new JTextField(10);
				tfSearch2=new JTextField(10);
				btnSearch=new JButton("Search");
				
				JPanel searchPanel = new JPanel();
				searchPanel.add(new JLabel("Search Type"));
				searchPanel.add(cbSearchType);
				searchPanel.add(tfSearch1);
				searchPanel.add(tfSearch2);
				searchPanel.add(btnSearch);
				
				add(searchPanel,BorderLayout.SOUTH);
				
				formPanel.add(btnPanel);
				add(formPanel,BorderLayout.NORTH);
				
				//Table
				
				model=new DefaultTableModel();
				table =new JTable(model);
				JScrollPane scrollPanel=new JScrollPane(table);
				add(scrollPanel,BorderLayout.CENTER);
				
				btnInsert.addActionListener(this);
				btnFetch.addActionListener(this);
				btnUpdate.addActionListener(this);
				btnDelete.addActionListener(this);
				btnOrderBY.addActionListener(this);
				btnSearch.addActionListener(this);
				btnDeleteAll.addActionListener(this);
				
				//Jdbc connection
				try {
					con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employees",
							"root","150@Tejas");
					st=con.createStatement();
					JOptionPane.showMessageDialog(this,
							"connected to database");
					setVisible(true);
				}
				catch(Exception e) {
					JOptionPane.showMessageDialog(this,
							"DB ERROR : "+e.getMessage());
				}
			}
			public void actionPerformed(ActionEvent ae) {
				try {
					if(ae.getSource()==btnInsert) {
						String q="insert into onkars_team_ois "
								+ "(name,age,gender,course, "
								+ "year,email,phone,address,gpa)"
								+ " values('"
								+tfName.getText()+"',"
								+tfAge.getText()+",'"
								+tfGender.getText()+"','"
								+tfCourse.getText()+"',"
								+tfYear.getText()+",'"
								+tfEmail.getText()+"','"
								+tfPhone.getText()+"','"
								+tfAddress.getText()+"',"
								+tfGpa.getText()+");";
						st.executeUpdate(q);
						JOptionPane.showMessageDialog(this,
								"Recored Inserted");
						
					}
					else if(ae.getSource()==btnFetch)
					{
						rs=st.executeQuery("select * from onkars_team_ois;");
						ResultSetMetaData rsmd=rs.getMetaData();
						int cols=rsmd.getColumnCount();
						
						model.setRowCount(0);
						model.setColumnCount(0);
						for(int i=1;i<=cols;i++)
						{
							model.addColumn(rsmd.getColumnName(i));
						}
						while(rs.next())
						{
							Object[]row=new Object[cols];
							for(int i=1;i<=cols;i++)
							{
								row[i-1]=rs.getObject(i);
							}
							model.addRow(row);
						}
					}
					else if(ae.getSource()==btnUpdate)
					{
						String q="update onkars_team_ois "
								+ " set gpa= "+tfGpa.getText()
								+" where name='"+tfName.getText()+"'";
						st.executeUpdate(q);
						JOptionPane.showMessageDialog(this,
								"Recored Updated");
						
						
					}
					else if(ae.getSource()==btnDelete)
					{
						String q="delete from onkars_team_ois "
								+" where name='"+tfName.getText()+"'";
						st.executeUpdate(q);
						JOptionPane.showMessageDialog(this,
								"Recored deleted");
						
						
					}
					else if(ae.getSource()==btnOrderBY)
					{
						rs=st.executeQuery("select * from onkars_team_ois order by gpa desc");
						ResultSetMetaData rsmd=rs.getMetaData();
						int cols=rsmd.getColumnCount();
						
						model.setRowCount(0);
						model.setColumnCount(0);
						for(int i=1;i<=cols;i++)
						{
							model.addColumn(rsmd.getColumnName(i));
						}
						while(rs.next())
						{
							Object[]row=new Object[cols];
							for(int i=1;i<=cols;i++)
							{
								row[i-1]=rs.getObject(i);
							}
							model.addRow(row);
						}
						
						
					}
					else if(ae.getSource()==btnSearch)
					{
					    String q = "select * from onkars_team_ois ";
					    String searchType =  (String) cbSearchType.getSelectedItem();

					    if(searchType.equals("WHERE GPA >")) {
					        q += "where gpa > " + tfSearch1.getText();
					    }
					    else if(searchType.equals("BETWEEN GPA")) {
					        q += "where gpa between " + tfSearch1.getText() + " and " + tfSearch2.getText();
					    }
					    else if(searchType.equals("LIKE Name")) {
					        q += "where name like '%" + tfSearch1.getText() + "%'";
					    }

					    rs = st.executeQuery(q);
					    ResultSetMetaData rsmd = rs.getMetaData();
					    int cols = rsmd.getColumnCount();

					    model.setRowCount(0);
					    model.setColumnCount(0);

					    for(int i=1; i<=cols; i++) {
					        model.addColumn(rsmd.getColumnName(i));
					    }

					    while(rs.next()) {
					        Object[] row = new Object[cols];
					        for(int i=1; i<=cols; i++) {
					            row[i-1] = rs.getObject(i);
					        }
					        model.addRow(row);
					    }
					}
					else if(ae.getSource()==btnDeleteAll)
					{
						String q="delete from onkars_team_ois";
						st.executeUpdate(q);
						JOptionPane.showMessageDialog(this,
								"Table data deleted");
					}

				}
				catch(Exception e) {
					JOptionPane.showMessageDialog(this,
							"ERROR : "+e.getMessage());
				}
			}
	public static void main(String[] args) 
	{
		
		 new UiJdbcProject(); 
		
	}

}
