import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Add_Record extends JFrame{

    JTextField txtname,txtemail,txtq,txtskill;
    JLabel heading,lblname,lblemail,lblq,lblskill,lbldob;
    JButton add,clear;

    Add_Record(){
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

        heading=new JLabel("ADD USER RECORD");
        heading.setFont(new Font("Times Roman",Font.BOLD,18));
        heading.setBounds(190,10,380,80);
        add(heading);

        lblname=new JLabel("Name:");
        lblname.setBounds(50,100,40,20);
		lblname.setFont(new Font("ink free",Font.PLAIN,15));
		add(lblname);

        txtname=new JTextField();
		txtname.setBounds(160,95,270,30);
		txtname.setFont(new Font("ink free",Font.PLAIN,15));
		add(txtname);

        lblemail=new JLabel("Email:");
        lblemail.setBounds(50,160,40,20);
		lblemail.setFont(new Font("ink free",Font.PLAIN,15));
		add(lblemail);

        txtemail=new JTextField();
		txtemail.setBounds(160,155,270,30);
		txtemail.setFont(new Font("ink free",Font.PLAIN,15));
		add(txtemail);

        lblq=new JLabel("Qualification:");
        lblq.setBounds(50,220,90,20);
		lblq.setFont(new Font("ink free",Font.PLAIN,15));
		add(lblq);

        txtq=new JTextField();
		txtq.setBounds(160,215,270,30);
		txtq.setFont(new Font("ink free",Font.PLAIN,15));
		add(txtq);




        lblskill=new JLabel("Skills:");
        lblskill.setBounds(50,280,45,20);
        lblskill.setFont(new Font("ink free",Font.PLAIN,15));
        add(lblskill);


        txtskill=new JTextField();
		txtskill.setBounds(160,275,270,30);
		txtskill.setFont(new Font("ink free",Font.PLAIN,15));
		add(txtskill);

        lbldob=new JLabel("DOB:");
        lbldob.setBounds(50,340,45,20);
        lbldob.setFont(new Font("ink free",Font.PLAIN,15));
        add(lbldob);


        String day[]={"Day","1","2","2","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"};

		JComboBox cb=new JComboBox(day);
		cb.setBounds(160,340,70,25);
		cb.setFont(new Font("Serif", Font.BOLD,16));
		add(cb);

		String mon[]={"Mon","Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};

		JComboBox cb1=new JComboBox(mon);
        cb1.setBounds(250,340,80,25);
        add(cb1);

        String year[]={"Year","2015","2016","2017","2018","2019","2020","2021","2022"};
        JComboBox cb2=new JComboBox(year);
        cb2.setBounds(350,340,80,25);
        add(cb2);

        add=new JButton("ADD");
        add.setBounds(170,400,100,25);
        add.setFocusable(false);
        add.setFont(new Font("ink free",Font.PLAIN,16));
        add(add);

        clear=new JButton("CLEAR");
        clear.setBounds(300,400,100,25);
        clear.setFocusable(false);
        clear.setFont(new Font("ink free",Font.PLAIN,16));
        add(clear);

     

       add.addActionListener(new ActionListener(){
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
                        String query="insert into user (name,email,qualification,skills,dob) value('"+name +"','"+email+"','"+q+"','"+skills+"','"+dob+"')";
                    
                        Statement st=conn.createStatement();
                        st.executeUpdate(query);

                        JOptionPane.showMessageDialog(null,"Record Added SuccessFully");
                        setVisible(false);
                        new Show_Records();
                        
                        }catch(Exception e){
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

           

        setSize(600,500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
    }

    public void clearText(){
                txtname.setText("");
                txtemail.setText("");
                txtq.setText("");
                txtskill.setText("");
            }

    public static void main(String [] arg){
        new Add_Record();
    }
}