package mgmt;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.*;

public class LoginForm {
	//global
	DBconnection dbc = new DBconnection();
	Statement stm = dbc.stm;
	
	LoginForm(){
		JFrame frame = new JFrame();
		
		JLabel lname = new JLabel("Username");
		lname.setBounds(50,10,120,30);
		frame.add(lname);
		JTextField tfname = new JTextField();
		tfname.setBounds(200,10,120,30);
		frame.add(tfname);
		
		JLabel lpass = new JLabel("Password");
		lpass.setBounds(50,60,120,30);
		frame.add(lpass);
		JPasswordField pfpass = new JPasswordField();
		pfpass.setBounds(200,60,120,30);
		frame.add(pfpass);
		
		JButton bok = new JButton("OK");
		bok.setBounds(50,110,120,30);
		frame.add(bok);
		bok.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				String sname = tfname.getText();
				@SuppressWarnings("deprecation")
				String spass = pfpass.getText();
				String sql = "SELECT * FROM `members` WHERE `name` = '"+sname+"' AND `pass` = '"+spass+"'";
				try {
					ResultSet rs = stm.executeQuery(sql);
					if(rs.next()) {
						new MMSFpjrevision();
						frame.dispose();
					}else {
						JOptionPane.showMessageDialog(null,"Please Check your name or password!");
					}
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}});
		
		JButton bcancel = new JButton("Cancel");
		bcancel.setBounds(200,110,120,30);
		frame.add(bcancel);
		bcancel.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				frame.dispose();
			}});
		
		frame.setSize(400,250);
		frame.setLayout(null);
		frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		new LoginForm();
	}
}
