import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
public class Buttons extends JButton implements ActionListener{
	
	private JTextField nameBar;
	private JTextField amountBar;
	private JTextField rankBar;
	private ArrayList <SaleRecords> buttonList;
	private String message;
	
	
	public Buttons(String text , JTextField nameBar , JTextField amountBar , JTextField rankBar , ArrayList<SaleRecords> buttonList ) {
		
		super(text);
		
		this.nameBar = nameBar;
		this.amountBar = amountBar;
		this.rankBar = rankBar;
		this.buttonList = buttonList;
		addActionListener(this);
	}


	@Override
	
	public void actionPerformed (ActionEvent e) {
		
		
		int amount = Integer.parseInt(amountBar.getText());
		String name = nameBar.getText();
		int rank = Integer.parseInt(rankBar.getText());
		

		
		SaleRecords recordList = new SaleRecords(amount , rank , name);
		
		buttonList.add(recordList);
		
		message = "Registration Successful\n\n" +
		          "Staff Name: " + name + "\n" +
		          "Sale Amount: " + amount + "\n" +
		          "Current Rank: " + rank + "\n\n" +
		          "The record has been added to the system";
	    
		JOptionPane.showMessageDialog(null, message);
	
         
	}

}
