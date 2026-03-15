import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class ListButton extends JButton	implements ActionListener {
	
	private ArrayList<SaleRecords> list;

	
	
	public ListButton(String text, ArrayList<SaleRecords> list) {
		super(text);
		
		this.list = list;
		addActionListener(this);
	}




	@Override
	public void actionPerformed(ActionEvent e) {
		
		String allData = "";
		
		list.sort((s1, s2) -> Integer.compare(s2.getterRating(), s1.getterRating()) );
				
		for(SaleRecords s : list) {
			
			allData += "Name: " + s.getterName() + " | Sales: " + s.gettersaleAmount() +  " | Rank: " + s.getterRating() + "\n";
			
		}
		
		JOptionPane.showMessageDialog(null, allData);
	}
	
}
