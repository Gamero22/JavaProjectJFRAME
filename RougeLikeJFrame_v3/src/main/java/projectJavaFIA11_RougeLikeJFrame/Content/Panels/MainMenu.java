package projectJavaFIA11_RougeLikeJFrame.Content.Panels;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class MainMenu extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnCloseGame;
	private JButton btnGoToSettings;
	private JButton btnLoadSavedGame;
	private JButton btnGoToCharSelect;
	JLabel GameName;
	/**
	 * Create the panel.
	 */
	public MainMenu() {
		setBounds(100, 100, 647, 438);
		setLayout(null);
		
		GameName = new JLabel("PLACEHOLDER");
		GameName.setBackground(new Color(128, 128, 128));
		GameName.setHorizontalAlignment(SwingConstants.CENTER);
		GameName.setBounds(125, 51, 352, 89);
		add(GameName);
		
		btnGoToCharSelect = new JButton("New Game");
		btnGoToCharSelect.setBounds(259, 177, 89, 23);
		add(btnGoToCharSelect);
		
		btnLoadSavedGame = new JButton("Load Game");
		btnLoadSavedGame.setBounds(259, 210, 89, 23);
		add(btnLoadSavedGame);
		
		btnGoToSettings = new JButton("Settings");
		btnGoToSettings.setBounds(259, 244, 89, 23);
		add(btnGoToSettings);
		
		btnCloseGame = new JButton("Exit");
		btnCloseGame.setBounds(259, 278, 89, 23);
		add(btnCloseGame);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	}
	
	public JButton getbtnGoToCharSelect() {
		return this.btnGoToCharSelect;
	}
	
	public JButton getbtnLoadSavedGame() {
		return this.btnLoadSavedGame;
	}
	
	public JButton getbtnGoToSettings() {
		return this.btnGoToSettings;
	}
	
	public JButton getbtnCloseGame() {
		return this.btnCloseGame;
	}
	
	public JPanel getPanel() {
		return this.contentPane;
	}
}
