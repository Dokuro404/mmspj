package mgmt;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MMSFpjrevision implements ActionListener , MouseListener {
	//global
	
	DBconnection dbc = new DBconnection();
	Statement stm = dbc.stm;
	
	File ffile;
	String sfile;
	String gsid = "";
	String gsname = "";
	String gsearchname = "";
	String gspass = "";
	String gsedu = "";
	String gssex = "";
	String gspost = "";
	String gsphoto = "";
	String gsaddr = "";
	
	JButton bupload = new JButton("Upload");
	JButton bget = new JButton("Get");
	JButton bset = new JButton("Set");
	JButton bshow = new JButton("Show");
	JButton binsert = new JButton("Insert");
	JButton bupdate = new JButton("Update");
	JButton bdelete = new JButton("Delete");
	JButton bsearchname = new JButton("Search-Name");
	JButton bsearchpost = new JButton("Search-Post");
	JButton breset = new JButton("Reset");
	JButton bdetail = new JButton("DetailForm");
	JButton bsearchsex = new JButton("Search-Sex");
	
	String[] post = {"Manager","Sale","Marketing","Supervisor","Cleaner"};
	String[] colnames = {"ID","Name","Password","Education","Gender","Post","Photo","Address"};
	
	JTextField tfid = new JTextField();
	JTextField tfname = new JTextField();
	JPasswordField pfpass = new JPasswordField();
	JCheckBox cbbsc = new JCheckBox("Bsc");
	JCheckBox cbmsc = new JCheckBox("Msc");
	ButtonGroup bg1 = new ButtonGroup();
	JRadioButton rbmale = new JRadioButton("Male");
	JRadioButton rbfemale = new JRadioButton("Female");
	JComboBox<String> combopost = new JComboBox<String>(post);
	JTextField tfphoto = new JTextField();
	JTextArea taaddr = new JTextArea();
	DefaultTableModel dftable = new DefaultTableModel();
	JTable table = new JTable(dftable);
	JTextField tfsearchname = new JTextField();
	JComboBox<String> combosearchpost = new JComboBox<String>(post);
	ButtonGroup searchbg1 = new ButtonGroup();
	JRadioButton rbsearchmale = new JRadioButton("Male");
	JRadioButton rbsearchfemale = new JRadioButton("Female");
	
	MMSFpjrevision(){
		JFrame frame = new JFrame("Members Management");
		
		JLabel lid = new JLabel("ID");
		lid.setBounds(50,10,120,30);
		frame.add(lid);
		tfid.setBounds(200,10,120,30);
		frame.add(tfid);
		
		JLabel lname = new JLabel("Name");
		lname.setBounds(50,60,120,30);
		frame.add(lname);
		tfname.setBounds(200,60,120,30);
		frame.add(tfname);
		
		JLabel lpass = new JLabel("Password");
		lpass.setBounds(50,110,120,30);
		frame.add(lpass);
		pfpass.setBounds(200,110,120,30);
		frame.add(pfpass);
		
		JLabel ledu = new JLabel("Education");
		ledu.setBounds(50,160,120,30);
		frame.add(ledu);
		cbbsc.setBounds(200,160,60,30);
		frame.add(cbbsc);
		cbmsc.setBounds(260,160,60,30);
		frame.add(cbmsc);
		
		JLabel lsex = new JLabel("Gender");
		lsex.setBounds(50,210,120,30);
		frame.add(lsex);
		rbmale.setBounds(200,210,60,30);
		frame.add(rbmale);
		rbfemale.setBounds(260,210,80,30);
		frame.add(rbfemale);
		bg1.add(rbmale);
		bg1.add(rbfemale);
		
		JLabel lpost = new JLabel("Post");
		lpost.setBounds(50,260,120,30);
		frame.add(lpost);
		combopost.setBounds(200,260,120,30);
		frame.add(combopost);
		
		JLabel lphoto = new JLabel("Photo");
		lphoto.setBounds(50,310,120,30);
		frame.add(lphoto);
		tfphoto.setBounds(200,310,120,30);
		frame.add(tfphoto);
		
		bupload.setBounds(320,310,80,30);
		frame.add(bupload);
		bupload.addActionListener(this);
		
		JLabel laddr = new JLabel("Address");
		laddr.setBounds(50,360,120,30);
		frame.add(laddr);
		taaddr.setBounds(200,360,120,60);
		frame.add(taaddr);
		
		tfsearchname.setBounds(50,490,120,30);
		frame.add(tfsearchname);
		
		combosearchpost.setBounds(350,490,120,30);
		frame.add(combosearchpost);
		
		rbsearchmale.setBounds(200,540,60,30);
		frame.add(rbsearchmale);
		rbsearchfemale.setBounds(260,540,80,30);
		frame.add(rbsearchfemale);
		searchbg1.add(rbsearchmale);
		searchbg1.add(rbsearchfemale);
		
		dftable.setColumnIdentifiers(colnames);
		table.addMouseListener(this);
		JScrollPane jsp = new JScrollPane(table);
		jsp.setBounds(400,10,550,400);
		frame.add(jsp);
		
		bget.setBounds(50,440,120,30);
		frame.add(bget);
		bget.addActionListener(this);
		
		bset.setBounds(200,440,120,30);
		frame.add(bset);
		bset.addActionListener(this);
		
		bshow.setBounds(350,440,120,30);
		frame.add(bshow);
		bshow.addActionListener(this);
		
		binsert.setBounds(500,440,120,30);
		frame.add(binsert);
		binsert.addActionListener(this);
		
		bupdate.setBounds(650,440,120,30);
		frame.add(bupdate);
		bupdate.addActionListener(this);
		
		bdelete.setBounds(800,440,120,30);
		frame.add(bdelete);
		bdelete.addActionListener(this);
		
		bsearchname.setBounds(200,490,120,30);
		frame.add(bsearchname);
		bsearchname.addActionListener(this);
		
		bsearchpost.setBounds(500,490,120,30);
		frame.add(bsearchpost);
		bsearchpost.addActionListener(this);
		
		breset.setBounds(650,490,120,30);
		frame.add(breset);
		breset.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				new MMSFpjrevision();
				frame.dispose();
			}});
		
		bdetail.setBounds(800,490,120,30);
		frame.add(bdetail);
		bdetail.addActionListener(this);
		
		bsearchsex.setBounds(50,540,120,30);
		frame.add(bsearchsex);
		bsearchsex.addActionListener(this);
		
		frame.setSize(1000, 700);
		frame.setLayout(null);
		frame.setVisible(true);
	}
	
	public void getfilename() {
		System.out.println("Getfilename");
		JFileChooser fc = new JFileChooser();
		int i = fc.showOpenDialog(fc);
		if(i == 0) {
			ffile = fc.getSelectedFile();
			sfile = ffile.getName();
			tfphoto.setText(sfile);
		}
		try {
			copyfile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void copyfile() throws IOException {
		FileInputStream fis = new FileInputStream(ffile);
		int size = (int) ffile.length();
		byte[] br = new byte[(int) size];
		File dfile = new File("images/"+sfile);
		FileOutputStream fos = new FileOutputStream(dfile);
		fis.read(br);
		fos.write(br);
		fis.close();
		fos.close();
	}
	
	@SuppressWarnings("deprecation")
	public void dataget() {
		System.out.println("getting");
		gsid = tfid.getText();
		System.out.println(gsid);
		gsname = tfname.getText();
		System.out.println(gsname);
		gspass = pfpass.getText();
		System.out.println(gspass);
		gsedu = "";
		if(cbbsc.isSelected()) {
			gsedu = "Bsc";
		}
		if(cbmsc.isSelected()) {
			gsedu += "Msc";
		}
		System.out.println(gsedu);
		gssex = "";
		if(rbmale.isSelected()) {
			gssex = "Male";
		}else {
			gssex = "Female";
		}
		System.out.println(gssex);
		gspost = (String) combopost.getSelectedItem();
		System.out.println(gspost);
		gsphoto = tfphoto.getText();
		System.out.println(gsphoto);
		gsaddr = taaddr.getText();
		System.out.println(gsaddr);
	}
	
	public void dataset() {
		System.out.println("setting");
		int row = table.getSelectedRow();
		System.out.println(row);
		if(table.getValueAt(row, 0) != null) {
			gsid = table.getValueAt(row,0).toString();
		}
		if(table.getValueAt(row, 1) != null) {
			gsname = table.getValueAt(row, 1).toString();
		}
		if(table.getValueAt(row, 2) != null) {
			gspass = table.getValueAt(row,2).toString();
		}
		if(table.getValueAt(row,3) !=null) {
			gsedu = table.getValueAt(row, 3).toString();
		}
		if(table.getValueAt(row,4) != null) {
			gssex = table.getValueAt(row, 4).toString();
		}
		if(table.getValueAt(row, 5) != null) {
			gspost = table.getValueAt(row, 5).toString();
		}
		if(table.getValueAt(row, 6) != null) {
			gsphoto = table.getValueAt(row, 6).toString();
		}
		if(table.getValueAt(row, 7) != null) {
			gsaddr = table.getValueAt(row, 7).toString();
		}
		tfid.setText(gsid);
		tfname.setText(gsname);
		pfpass.setText(gspass);
		cbbsc.setSelected(false);
		cbmsc.setSelected(false);
		if(gsedu.equals("BscMsc")) {
			cbbsc.setSelected(true);
			cbmsc.setSelected(true);
		}
		if(gsedu.equals("Bsc")) {
			cbbsc.setSelected(true);
		}
		if(gsedu.equals("Msc")) {
			cbmsc.setSelected(true);
		}
		rbmale.setSelected(false);
		rbfemale.setSelected(false);
		if(gssex.equals("Male")) {
			rbmale.setSelected(true);
		}
		if(gssex.equals("Female")){
			rbfemale.setSelected(true);
		}
		combopost.setSelectedItem(gspost);
		tfphoto.setText(gsphoto);
		taaddr.setText(gsaddr);
	}
	
	public void datashow() {
		String sql = "SELECT * FROM members";
		try {
			ResultSet rs = stm.executeQuery(sql);
			datatable(rs);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void datatable(ResultSet rs) {
		dftable.setRowCount(0);
		try {
			while(rs.next()) {
				String lsid = rs.getString("id");
				String lsname = rs.getString("name");
				String lspass = rs.getString("pass");
				String lsedu = rs.getString("edu");
				String lssex = rs.getString("sex");
				String lspost = rs.getString("post");
				String lsphoto = rs.getString("photo");
				String lsaddr = rs.getString("addr");
				dftable.addRow(new Object[] {lsid,lsname,lspass,lsedu,lssex,lspost,lsphoto,lsaddr});
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void datainsert() {
		System.out.println("Inserting");
		String sql = "INSERT INTO members (name,pass,edu,sex,post,photo,addr) VALUES ('"+gsname+"','"+gspass+"','"+gsedu+"','"+gssex+"','"+gspost+"','"+gsphoto+"','"+gsaddr+"')";
		if(gsname.equals("")) {
			JOptionPane.showMessageDialog(null,"Please Fill your data!");
		}else {
		try {
			stm.executeUpdate(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
	
	public void dataupdate() {
		System.out.println("updating");
		//String sql = "UPDATE members SET name = "+gsname+", pass = "+gspass+", edu = "+gsedu+", sex = "+gssex+", post = "+gspost+", photo = "+gsphoto+", addr = "+gsaddr+" WHERE id = "+gsid;
		//UPDATE `members` SET `name` = 'wer', `pass` = 'wer', `edu` = 'wer', `sex` = 'wer', `post` = 'wer', `photo` = 'wer', `addr` = 'wer' WHERE `members`.`id` = 2
		String sql = "UPDATE `members` SET `name` = '"+gsname+"', `pass` = '"+gspass+"', `edu` = '"+gsedu+"', `sex` = '"+gssex+"', `post` = '"+gspost+"', `photo` = '"+gsphoto+"', `addr` = '"+gsaddr+"' WHERE `members`.`id` = " + gsid;
		try {
			stm.executeUpdate(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void datadelete() {
		System.out.println("Deleting");
		String sql = "DELETE FROM members WHERE id =" + gsid;
		try {
			stm.executeUpdate(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void searchname() {
		System.out.println("Search Name");
		String searchname = tfsearchname.getText();
		String sql = "SELECT * FROM `members` WHERE `name` LIKE '"+searchname+"'";
		try {
			ResultSet rs = stm.executeQuery(sql);
			datatable(rs);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void searchpost() {
		System.out.println("Search Post");
		String searchpost = combosearchpost.getSelectedItem().toString();
		String sql = "SELECT * FROM `members` WHERE `post` = '"+searchpost+"'";
		try {
			ResultSet rs = stm.executeQuery(sql);
			datatable(rs);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void searchsex() {
		System.out.println("Search Gender");
		String searchsex = "";
		if(rbsearchmale.isSelected()) {
			searchsex = "Male";
		}
		if(rbsearchfemale.isSelected()) {
			searchsex = "Female";
		}
		String sql = "SELECT * FROM `members` WHERE `sex` = '"+searchsex+"'";
		try {
			ResultSet rs = stm.executeQuery(sql);
			datatable(rs);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void datadetail() {
		System.out.println("Detail");
		if(gsid.equals("")) {
			JOptionPane.showMessageDialog(null,"Please Select Some data to view!");
		}else {
			new Detailform(gsid);
		}
	}
	
	public static void main(String[] args) {
		new MMSFpjrevision();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		JButton btn = (JButton) e.getSource();
		if(btn == bupload) {
			getfilename();
		}
		if(btn == bget) {
			dataget();
		}
		if(btn == bset) {
			dataset();
		}
		if(btn == bshow) {
			datashow();
		}
		if(btn == binsert) {
			dataget();
			datainsert();
			datashow();
		}
		if(btn == bupdate) {
			dataget();
			dataupdate();
			datashow();
		}
		if(btn == bdelete) {
			dataget();
			datadelete();
			datashow();
		}
		if(btn == bsearchname) {
			dataget();
			searchname();
		}
		if(btn == bsearchpost) {
			searchpost();
		}
		if(btn == bdetail) {
			datadetail();
		}
		if(btn == bsearchsex) {
			searchsex();
		}
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		dataset();
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}