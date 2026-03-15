import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
//import java.util.Collection;
public class ProjectView extends JFrame {
	
	public ProjectView() {
		ArrayList <SaleRecords> recordList  = new ArrayList<>();
		JTextField nameBar = new JTextField(10);
		JTextField amountBar = new JTextField(10);
		JTextField rankBar = new JTextField(10);
		
		
		
		Buttons recordButton = new Buttons("Record", nameBar , amountBar , rankBar , recordList );
		
		ListButton showButton = new ListButton("Show Record List" , recordList);
		
		this.setLayout(new FlowLayout());
		setTitle("");
		setSize(550, 600);
		
		setLayout(new GridLayout (4 , 2 , 10 ,10));
		
		add(new JLabel ("Staff Name: "));
		add(nameBar);
		
		add(new JLabel ("Sale Amount: "));
		add(amountBar);
		
		add(new JLabel ("Current Rank (1 - 10) : "));
		add(rankBar);
		
		
		add(recordButton);	
		
		
		add (showButton);
		
		
		
		
		
		
	
		setVisible(true);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	

}
