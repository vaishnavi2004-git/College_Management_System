package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
import java.util.Date;

public class TeacherLeave extends JFrame implements ActionListener {

    JComboBox<String> cEmpId; 
    Choice ctime;
    JDateChooser dcdate;
    JButton submit, cancel;

    public TeacherLeave() {
        setSize(500, 550);
        setLocation(550, 100);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Apply Leave (Teacher)");
        heading.setBounds(40, 50, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblEmpId = new JLabel("Select Employee Id");
        lblEmpId.setBounds(60, 100, 200, 20);
        lblEmpId.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblEmpId);

        cEmpId = new JComboBox<>(); // Use JComboBox for Employee ID
        cEmpId.setBounds(60, 130, 200, 25);
        add(cEmpId);

        // Populate JComboBox with employee IDs from the database
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT empId FROM teacher");
            while (rs.next()) {
                cEmpId.addItem(rs.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lbldate = new JLabel("Date");
        lbldate.setBounds(60, 180, 200, 20);
        lbldate.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lbldate);

        dcdate = new JDateChooser();
        dcdate.setBounds(60, 210, 200, 25);
        dcdate.setMinSelectableDate(new Date()); // Disable past dates
        add(dcdate);

        JLabel lbltime = new JLabel("Time Duration");
        lbltime.setBounds(60, 260, 200, 20);
        lbltime.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lbltime);

        ctime = new Choice();
        ctime.setBounds(60, 290, 200, 20);
        ctime.add("Full Day");
        ctime.add("Half Day");
        add(ctime);

        submit = new JButton("Submit");
        submit.setBounds(60, 350, 100, 25);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(200, 350, 100, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String employeeId = (String) cEmpId.getSelectedItem();
            String date = ((JTextField) dcdate.getDateEditor().getUiComponent()).getText();
            String duration = ctime.getSelectedItem();

            // Basic validation
            if (employeeId == null || date.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select an Employee ID and a date.");
                return;
            }

            String query = "INSERT INTO teacherleave VALUES('" + employeeId + "', '" + date + "', '" + duration + "')";

            try {
                Conn c = new Conn();
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Leave Confirmed");
                setVisible(false);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error while applying leave. Please try again.");
                e.printStackTrace();
            }
        } else {
            setVisible(false);

        }
    }

    public static void main(String[] args) {
        new TeacherLeave();
    }
}
