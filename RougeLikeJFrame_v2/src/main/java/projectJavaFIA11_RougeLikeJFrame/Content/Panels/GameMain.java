package projectJavaFIA11_RougeLikeJFrame.Content.Panels;

import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.GridBagLayout;
import javax.swing.SwingConstants;
import javax.swing.JTable;

public class GameMain extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable tableMiniMap;

	/**
	 * Create the panel.
	 */
	public GameMain() {
		setLayout(null);
		
		JLabel lblCharName = new JLabel("Char name placeholder");
		lblCharName.setBounds(10, 11, 110, 14);
		add(lblCharName);
		
		JPanel panelCharStatsIngame = new JPanel();
		panelCharStatsIngame.setBackground(new Color(192, 192, 192));
		panelCharStatsIngame.setBounds(10, 36, 110, 305);
		add(panelCharStatsIngame);
		GridBagLayout gbl_panelCharStatsIngame = new GridBagLayout();
		gbl_panelCharStatsIngame.columnWidths = new int[]{0};
		gbl_panelCharStatsIngame.rowHeights = new int[]{0};
		gbl_panelCharStatsIngame.columnWeights = new double[]{Double.MIN_VALUE};
		gbl_panelCharStatsIngame.rowWeights = new double[]{Double.MIN_VALUE};
		panelCharStatsIngame.setLayout(gbl_panelCharStatsIngame);
		
		JButton btnOpenInventory = new JButton("Inventory");
		btnOpenInventory.setBounds(10, 352, 110, 40);
		add(btnOpenInventory);
		
		JLabel lblCurrentLocationName = new JLabel("Location name placeholder");
		lblCurrentLocationName.setHorizontalAlignment(SwingConstants.CENTER);
		lblCurrentLocationName.setBounds(130, 11, 430, 14);
		add(lblCurrentLocationName);
		
		JButton btnGoToMainMenu = new JButton("Menu");
		btnGoToMainMenu.setBounds(570, 352, 110, 40);
		add(btnGoToMainMenu);
		
		JButton btnGoToSetting = new JButton("Settings");
		btnGoToSetting.setBounds(570, 301, 110, 40);
		add(btnGoToSetting);
		
		JButton btnLoadGame = new JButton("Load");
		btnLoadGame.setBounds(570, 250, 110, 40);
		add(btnLoadGame);
		
		JButton btnSaveGame = new JButton("Save");
		btnSaveGame.setBounds(570, 199, 110, 40);
		add(btnSaveGame);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 217));
		panel.setBounds(130, 36, 430, 356);
		add(panel);
		panel.setLayout(null);
		
		JButton btnMoveDown = new JButton("\\/");
		btnMoveDown.setBounds(170, 315, 89, 41);
		panel.add(btnMoveDown);
		
		JButton btnMoveUp = new JButton("/\\");
		btnMoveUp.setBounds(170, 0, 89, 41);
		panel.add(btnMoveUp);
		
		JButton btnMoveLeft = new JButton("<");
		btnMoveLeft.setBounds(0, 124, 41, 89);
		panel.add(btnMoveLeft);
		
		JButton btnMoveRight = new JButton(">");
		btnMoveRight.setBounds(389, 124, 41, 89);
		panel.add(btnMoveRight);
		
		JLabel lblEntryRequirements = new JLabel("Entry requirements placeholder");
		lblEntryRequirements.setBackground(new Color(230, 255, 255));
		lblEntryRequirements.setHorizontalAlignment(SwingConstants.CENTER);
		lblEntryRequirements.setBounds(117, 44, 190, 14);
		panel.add(lblEntryRequirements);
		
		tableMiniMap = new JTable();
		tableMiniMap.setBounds(570, 36, 110, 110);
		add(tableMiniMap);

	}
}