import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Main extends JFrame 
{
    
    JButton add,read,update,delete;

    JLabel heading;


    Main(){
        super("Crud Using Swing");
        setLayout(null);

        heading=new JLabel("WELCOME TO MY PROJECT");
        heading.setFont(new Font("Times Roman",Font.BOLD,18));
        heading.setBounds(160,0,380,120);
        add(heading);

        add=new JButton("ADD RECORD");
        add.setFocusable(false);
        add.setBounds(190,100,200,50);
		add.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(add);

        read=new JButton("SHOW RECORD");
        read.setFocusable(false);
        read.setBounds(190,170,200,50);
		read.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(read);


        update=new JButton("UPDATE RECORD");
        update.setFocusable(false);
        update.setBounds(190,230,200,50);
		update.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(update);

        delete=new JButton("DELECT RECORD");
        delete.setFocusable(false);
        delete.setBounds(190,290,200,50);
		delete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(delete);


        add.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                setVisible(false);
                new Add_Record();
            }
        });

        read.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                setVisible(false);
                new Show_Records();
            }
        });


        update.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                setVisible(false);
                new Update_record();
            }
        });


        delete.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                new Delete_Record();
            }
        });


        setSize(600,500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
    }

    public static void main(String [] arg){
        new Main();
    }
}