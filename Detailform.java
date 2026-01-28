package mgmt;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.*;

public class Detailform {
	//global
	
	DBconnection dbc = new DBconnection();
	Statement stm = dbc.stm;
	
	Detailform(String gsid){
		String dsid = gsid;
		JFrame frame = new JFrame("DetailForm");
		
		JLabel lphoto = new JLabel("Photo");
		lphoto.setBounds(50,10,150,150);
		frame.add(lphoto);
		//lphoto.setIcon(new ImageIcon("images/boy6.jpg"));
		
		JLabel lid = new JLabel("ID");
		lid.setBounds(50,170,120,30);
		frame.add(lid);
		JLabel pid = new JLabel("Personal ID");
		pid.setBounds(200,170,120,30);
		frame.add(pid);
		
		JLabel lname = new JLabel("Name");
		lname.setBounds(50,220,120,30);
		frame.add(lname);
		JLabel pname = new JLabel("Person name");
		pname.setBounds(200,220,120,30);
		frame.add(pname);
		
		JLabel lpass = new JLabel("Password");
		lpass.setBounds(50,270,120,30);
		frame.add(lpass);
		JLabel ppass = new JLabel("Personal password");
		ppass.setBounds(200,270,120,30);
		frame.add(ppass);
		
		JLabel ledu = new JLabel("Education");
		ledu.setBounds(50,320,120,30);
		frame.add(ledu);
		JLabel pedu = new JLabel("Education Status");
		pedu.setBounds(200,320,120,30);
		frame.add(pedu);
		
		JLabel lsex = new JLabel("Gender");
		lsex.setBounds(50,370,120,30);
		frame.add(lsex);
		JLabel psex = new JLabel("Person Gender");
		psex.setBounds(200,370,120,30);
		frame.add(psex);
		
		JLabel lpost = new JLabel("Position");
		lpost.setBounds(50,420,120,30);
		frame.add(lpost);
		JLabel ppost = new JLabel("Personal Position");
		ppost.setBounds(200,420,120,30);
		frame.add(ppost);
		
		JLabel laddr = new JLabel("Address");
		laddr.setBounds(50,470,120,30);
		frame.add(laddr);
		JLabel paddr = new JLabel("Personal Address");
		paddr.setBounds(200,470,120,30);
		frame.add(paddr);
		
		//detailform database
		String sql = "SELECT * FROM members WHERE id ="+dsid;
		try {
			ResultSet rs = stm.executeQuery(sql);
			while(rs.next()) {
				String sid = rs.getString("id");
				String sname = rs.getString("name");
				String spass = rs.getString("pass");
				String sedu = rs.getString("edu");
				String ssex = rs.getString("sex");
				String spost = rs.getString("post");
				String sphoto = rs.getString("photo");
				String saddr = rs.getString("addr");
				
				pid.setText(sid);
				pname.setText(sname);
				ppass.setText(spass);
				pedu.setText(sedu);
				psex.setText(ssex);
				ppost.setText(spost);
				lphoto.setIcon(new ImageIcon("images/"+sphoto));
				paddr.setText(saddr);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		frame.setSize(400,600);
		frame.setLayout(null);
		frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		//new Detailform();
	}
}