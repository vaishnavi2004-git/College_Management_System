package university.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class Marks extends JFrame implements ActionListener {
    
    String rollno;
    JButton cancel;
    JTable table;
    
    Marks(String rollno) {
        this.rollno = rollno;
        
        setSize(500, 600);
        setLocation(500, 100);
        setLayout(null);
        
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading = new JLabel("Savitribai Phule University");
        heading.setBounds(100, 10, 500, 25);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);
        
        JLabel subheading = new JLabel("Result of Examination 2024");
        subheading.setBounds(100, 50, 500, 20);
        subheading.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(subheading);
        
        JLabel lblrollno = new JLabel("Roll Number: " + rollno);
        lblrollno.setBounds(60, 100, 500, 20);
        lblrollno.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblrollno);
        
        JLabel lblsemester = new JLabel();
        lblsemester.setBounds(60, 130, 500, 20);
        lblsemester.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblsemester);
        
        
        String[] columnNames = { "Subject", "Marks" };
        String[][] data = new String[5][2]; // 5 subjects
        
       
        try {
            Conn c = new Conn();
            
            
            ResultSet rs1 = c.s.executeQuery("SELECT * FROM subject WHERE rollno = '"+rollno+"'");
            if(rs1.next()) {
                data[0][0] = rs1.getString("subject1");
                data[1][0] = rs1.getString("subject2");
                data[2][0] = rs1.getString("subject3");
                data[3][0] = rs1.getString("subject4");
                data[4][0] = rs1.getString("subject5");
            }
            
           
            ResultSet rs2 = c.s.executeQuery("SELECT * FROM marks WHERE rollno = '"+rollno+"'");
            if(rs2.next()) {
                data[0][1] = rs2.getString("marks1");
                data[1][1] = rs2.getString("marks2");
                data[2][1] = rs2.getString("marks3");
                data[3][1] = rs2.getString("marks4");
                data[4][1] = rs2.getString("marks5");
                lblsemester.setText("Semester: " + rs2.getString("semester"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        table = new JTable(data, columnNames);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(60, 180, 380, 150);
        add(sp);
        
        cancel = new JButton("Back");
        cancel.setBounds(250, 500, 120, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        setVisible(false); 
    }
    
    public static void main(String[] args) {
        new Marks("12345");
    }
}
