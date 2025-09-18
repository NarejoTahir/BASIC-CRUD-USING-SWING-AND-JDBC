
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.io.*;
import java.sql.*;

public class Delete_Record extends JFrame{
    JTable table;
	DefaultTableModel model;
	Object [] row;
    JLabel heading;

    Delete_Record(){
        super("CRUD Using Swing");
        setLayout(null);


        JLabel back=new JLabel("Back");
        back.setBounds(30,05,80,20);
        back.setFont(new Font("Times Roman",Font.BOLD,15));
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(back);


        back.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent me){
                setVisible(false);
                new Main();
            }
        });


        heading=new JLabel("DELETE USER RECORD");
        heading.setFont(new Font("Times Roman",Font.BOLD,18));
        heading.setBounds(190,10,380,80);
        add(heading);

        table=new JTable();
        row=new Object[6];
        String columns[]={"User ID","Name","Email","Qualification","Skills","Date Of Birth"};

        model=new DefaultTableModel();
		model.setColumnIdentifiers(columns);
		table.setModel(model);


		JScrollPane pane=new JScrollPane(table);
		pane.setBounds(45,100,500,300);
        add(pane);


        try{
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
            String sql="Select * From user";
           
            Statement st=conn.createStatement();
            ResultSet rs=st.executeQuery(sql);
           
           
           
            while(rs.next()){
                    row[0]=rs.getInt(1);
                    row[1]=rs.getString(2);
                    row[2]=rs.getString(3);
                    row[3]=rs.getString(4);
                    row[4]=rs.getString(5);
                    row[5]=rs.getString(6);

                    model.addRow(row);
            }
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null,"Something Went Wrong"+e);
            System.out.print("Something Went Wrong" +e);
        }

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int i = table.getSelectedRow();
                int id=Integer.parseInt(model.getValueAt(i,0).toString());

                try{

                    Class.forName("com.mysql.jdbc.Driver");
                    Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
                    String query="delete from user where user_id='"+id+"'";

                    Statement st=conn.createStatement();
                    st.executeUpdate(query);

                   JOptionPane.showMessageDialog(null,"Record Deleted");
                   setVisible(false);
                   new Show_Records();
                   

                }catch(Exception ex){
                   JOptionPane.showMessageDialog(null,"SOmething Went Wrong");
            
        }
                
      }

    });

        setSize(600,500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
    }
    }
