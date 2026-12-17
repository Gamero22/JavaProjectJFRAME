package ProjectJavaFIA11.RougeLikeJFrame;

import javax.swing.JPanel;
import javax.swing.JButton;

public class characterSelection extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public characterSelection() {
		setLayout(null);
		
		JButton btnNewButton = new JButton("back");
		btnNewButton.setBounds(118, 122, 89, 23);
		add(btnNewButton);

	}

	public JPanel getPanel() {
		return this;
	}
}
