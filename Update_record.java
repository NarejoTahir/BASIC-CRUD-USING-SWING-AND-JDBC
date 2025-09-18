import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.io.*;
import java.sql.*;

public class Update_record extends JFrame{

    JTable table;
	DefaultTableModel model;
	Object [] row;
    JPanel panel;
    JFrame frame;
    JTextField txtname,txtemail,txtq,txtskill;
    JLabel heading1,heading,lblname,lblemail,lblq,lblskill,lbldob;
    JButton update,clear;


    Update_record(){
        frame=new JFrame();
		frame.setLayout(null);


        heading=new JLabel("UPDATE USER RECORD");
        heading.setFont(new Font("Times Roman",Font.BOLD,18));
        heading.setBounds(190,10,380,80);
        frame.add(heading);

        heading1=new JLabel("Click The Record To Update");
        heading1.setFont(new Font("Times Roman",Font.PLAIN,14));
        heading1.setBounds(200,40,380,80);
        frame.add(heading1);

        JLabel back=new JLabel("Back");
        back.setBounds(30,05,80,20);
        back.setFont(new Font("Times Roman",Font.BOLD,15));
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        frame.add(back);


        back.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent me){
                frame.setVisible(false);
                new Main();
            }
        });

        table=new JTable();
        row=new Object[6];
        String columns[]={"User ID","Name","Email","Qualification","Skills","Date Of Birth"};

        model=new DefaultTableModel();
		model.setColumnIdentifiers(columns);
		table.setModel(model);


		JScrollPane pane=new JScrollPane(table);
		pane.setBounds(45,100,500,300);
        frame.add(pane);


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
        }

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int i = table.getSelectedRow();

                int id=Integer.parseInt(model.getValueAt(i,0).toString());
                String name=model.getValueAt(i,1).toString();
                String email=model.getValueAt(i,2).toString();
                String qualification=model.getValueAt(i,3).toString();
                String skill=model.getValueAt(i,4).toString();
                String dob=model.getValueAt(i,5).toString();

                frame.setVisible(false);
                Updaterecord(id,name,email,qualification,skill,dob);
      }

    });

        frame.setSize(600,500);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
    }

    public void Updaterecord(int id,String name,String email,String q,String skill,String dob){
        
        panel=new JPanel();
        panel.setLayout(null);
		panel.setBounds(0,0,600,500);

        JLabel back=new JLabel("Back");
        back.setBounds(30,05,80,20);
        back.setFont(new Font("Times Roman",Font.BOLD,15));
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(back);


        back.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent me){
                panel.setVisible(false);
                new Main();
            }
        });

        heading=new JLabel("UPDATE USER RECORD");
        heading.setFont(new Font("Times Roman",Font.BOLD,18));
        heading.setBounds(190,10,380,80);
        panel.add(heading);

        lblname=new JLabel("Name:");
        lblname.setBounds(50,100,40,20);
		lblname.setFont(new Font("ink free",Font.PLAIN,15));
		panel.add(lblname);

        txtname=new JTextField();
		txtname.setBounds(160,95,270,30);
		txtname.setFont(new Font("ink free",Font.PLAIN,15));
        txtname.setText(name);
		panel.add(txtname);

        lblemail=new JLabel("Email:");
        lblemail.setBounds(50,160,40,20);
		lblemail.setFont(new Font("ink free",Font.PLAIN,15));
		panel.add(lblemail);

        txtemail=new JTextField();
		txtemail.setBounds(160,155,270,30);
		txtemail.setFont(new Font("ink free",Font.PLAIN,15));
        txtemail.setText(email);
		panel.add(txtemail);

        lblq=new JLabel("Qualification:");
        lblq.setBounds(50,220,90,20);
		lblq.setFont(new Font("ink free",Font.PLAIN,15));
		panel.add(lblq);

        txtq=new JTextField();
		txtq.setBounds(160,215,270,30);
		txtq.setFont(new Font("ink free",Font.PLAIN,15));
        txtq.setText(q);
		panel.add(txtq);




        lblskill=new JLabel("Skills:");
        lblskill.setBounds(50,280,45,20);
        lblskill.setFont(new Font("ink free",Font.PLAIN,15));
        panel.add(lblskill);


        txtskill=new JTextField();
		txtskill.setBounds(160,275,270,30);
		txtskill.setFont(new Font("ink free",Font.PLAIN,15));
        txtskill.setText(skill);
		panel.add(txtskill);

        lbldob=new JLabel("DOB:");
        lbldob.setBounds(50,340,45,20);
        lbldob.setFont(new Font("ink free",Font.PLAIN,15));
        panel.add(lbldob);


        String day[]={"Day","1","2","2","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"};

		JComboBox cb=new JComboBox(day);
		cb.setBounds(160,340,70,25);
		cb.setFont(new Font("Serif", Font.BOLD,16));
		panel.add(cb);

		String mon[]={"Mon","Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};

		JComboBox cb1=new JComboBox(mon);
        cb1.setBounds(250,340,80,25);
        panel.add(cb1);

        String year[]={"Year","2015","2016","2017","2018","2019","2020","2021","2022"};
        JComboBox cb2=new JComboBox(year);
        cb2.setBounds(350,340,80,25);
        panel.add(cb2);

        update=new JButton("UPDATE");
        update.setBounds(170,400,100,25);
        update.setFocusable(false);
        update.setFont(new Font("ink free",Font.PLAIN,16));
        panel.add(update);

        clear=new JButton("CLEAR");
        clear.setBounds(300,400,100,25);
        clear.setFocusable(false);
        clear.setFont(new Font("ink free",Font.PLAIN,16));
        panel.add(clear);

        update.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                String name=txtname.getText();
                String email=txtemail.getText();
                String q=txtq.getText();
                String skills=txtskill.getText();
                String day=cb.getSelectedItem().toString();
				String mon=cb1.getSelectedItem().toString();
				String year=cb2.getSelectedItem().toString();
				String dob=day+"/"+mon+"/"+year;


                try{
                    Class.forName("com.mysql.jdbc.Driver");
                    Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
                    String query="update user set name='"+name+"', email='"+email+"',qualification='"+q+"',skills='"+skills+"',dob='"+dob+"' where user_id='"+id+"'";
                
                    Statement st=conn.createStatement();
                    st.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,"Record Updated SuccessFully");
                    panel.setVisible(false);
                    new Show_Records();
                
                    }catch(Exception e){
                        // System.out.println(name + email+ qualification + skills + dob + id);
                       JOptionPane.showMessageDialog(null,"Something Went Wrong");
                    }

                        clearText();
                

            }
       });

       clear.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                clearText();
            }
       });

        add(panel);

       	setSize(600,500);
		setLocationRelativeTo(null);
		setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public void clearText(){
                txtname.setText("");
                txtemail.setText("");
                txtq.setText("");
                txtskill.setText("");
            }

    public static void main(String arg[]){
        new Update_record();
    }
}    