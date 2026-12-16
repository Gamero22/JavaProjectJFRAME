package ProjectJavaFIA11.RougeLikeJFrame;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnCloseGame;
	private JButton btnGoToSettings;
	private JButton btnLoadSavedGame;
	private JButton btnGoToCharSelect;
	JLabel GameName;

	
	
	public MainFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 647, 438);
		getContentPane().setLayout(null);
		
		GameName = new JLabel("PLACEHOLDER");
		GameName.setBackground(new Color(128, 128, 128));
		GameName.setHorizontalAlignment(SwingConstants.CENTER);
		GameName.setBounds(125, 51, 352, 89);
		getContentPane().add(GameName);
		
		btnGoToCharSelect = new JButton("New Game");
		btnGoToCharSelect.setBounds(259, 177, 89, 23);
		getContentPane().add(btnGoToCharSelect);
		
		btnLoadSavedGame = new JButton("Load Game");
		btnLoadSavedGame.setBounds(259, 210, 89, 23);
		getContentPane().add(btnLoadSavedGame);
		
		btnGoToSettings = new JButton("Settings");
		btnGoToSettings.setBounds(259, 244, 89, 23);
		getContentPane().add(btnGoToSettings);
		
		btnCloseGame = new JButton("Exit");
		btnCloseGame.setBounds(259, 278, 89, 23);
		getContentPane().add(btnCloseGame);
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
