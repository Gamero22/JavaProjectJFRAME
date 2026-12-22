package projectJavaFIA11_RougeLikeJFrame.Content.Panels;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.Color;
import javax.swing.JTable;
import javax.swing.JTextArea;
import java.awt.GridBagLayout;

public class CharacterSelection extends JPanel {

	private static final long serialVersionUID = 1L;
	private JButton btnGoToMainMenu;
	private JPanel panelCharStats;

	/**
	 * Create the panel.
	 */
	public CharacterSelection() {
		setLayout(null);
		
		btnGoToMainMenu = new JButton("Return");
		btnGoToMainMenu.setBounds(10, 351, 108, 53);
		add(btnGoToMainMenu);
		
		JComboBox cmbBoxCharSelectList = new JComboBox();
		cmbBoxCharSelectList.setBounds(10, 40, 231, 22);
		add(cmbBoxCharSelectList);
		
		JLabel lblSelectedCharName = new JLabel("Character Name Placeholder");
		lblSelectedCharName.setHorizontalAlignment(SwingConstants.CENTER);
		lblSelectedCharName.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblSelectedCharName.setBounds(251, 15, 454, 14);
		add(lblSelectedCharName);
		
		JButton btnStartGame = new JButton("Confirm");
		btnStartGame.setBounds(597, 351, 108, 53);
		add(btnStartGame);
		
		JPanel paneSelectedCharDesc = new JPanel();
		paneSelectedCharDesc.setBackground(new Color(230, 230, 230));
		paneSelectedCharDesc.setBounds(251, 40, 454, 300);
		add(paneSelectedCharDesc);
		paneSelectedCharDesc.setLayout(null);
		
		JLabel lblCharStats = new JLabel("Stats:");
		lblCharStats.setBounds(10, 11, 46, 14);
		paneSelectedCharDesc.add(lblCharStats);
		
		JTextArea textAreaSelectedCharSkillDesc = new JTextArea();
		textAreaSelectedCharSkillDesc.setBackground(new Color(192, 192, 192));
		textAreaSelectedCharSkillDesc.setBounds(66, 187, 378, 102);
		paneSelectedCharDesc.add(textAreaSelectedCharSkillDesc);
		
		JLabel lblCharSkills = new JLabel("Skills:");
		lblCharSkills.setBounds(10, 192, 46, 14);
		paneSelectedCharDesc.add(lblCharSkills);
		
		panelCharStats = new JPanel();
		panelCharStats.setBackground(new Color(192, 192, 192));
		panelCharStats.setBounds(66, 11, 378, 165);
		paneSelectedCharDesc.add(panelCharStats);
		GridBagLayout gbl_panelCharStats = new GridBagLayout();
		gbl_panelCharStats.columnWidths = new int[]{0};
		gbl_panelCharStats.rowHeights = new int[]{0};
		gbl_panelCharStats.columnWeights = new double[]{Double.MIN_VALUE};
		gbl_panelCharStats.rowWeights = new double[]{Double.MIN_VALUE};
		panelCharStats.setLayout(gbl_panelCharStats);
		
		JLabel lblNewLabel = new JLabel("Select your character");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(10, 15, 231, 14);
		add(lblNewLabel);

	}
	
	public JButton getBtnGoToMainMenu()
	{
		return btnGoToMainMenu;
	}

	public JPanel getPanel() {
		return this;
	}
}