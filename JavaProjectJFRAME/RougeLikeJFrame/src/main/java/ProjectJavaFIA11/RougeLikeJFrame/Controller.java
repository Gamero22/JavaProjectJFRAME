package ProjectJavaFIA11.RougeLikeJFrame;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Controller {
	public Controller(){
		MainFrame mainFrame = new MainFrame();
		mainMenu mainGui = new mainMenu();
		
		characterSelection characterGui = new characterSelection();
		loadSave loadGui = new loadSave();
		changeSettings settingsGui = new changeSettings();
		
		
		
		
		mainFrame.setVisible(true);
		mainFrame.setPanel(mainGui);
		
		mainGui.getbtnGoToCharSelect().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				mainFrame.getContentPane().setVisible(false);
				mainFrame.setPanel(characterGui.getPanel());
				mainFrame.getContentPane().setVisible(true);
			}
		});
		
		mainGui.getbtnLoadSavedGame().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				mainFrame.getContentPane().setVisible(false);
				mainFrame.setPanel(loadGui.getPanel());
				mainFrame.getContentPane().setVisible(true);
			}
		});
		
		mainGui.getbtnGoToSettings().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				mainFrame.getContentPane().setVisible(false);
				mainFrame.setPanel(settingsGui);
				mainFrame.getContentPane().setVisible(true);
			}
		});
		
		mainGui.getbtnCloseGame().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				
			}
		});

		
	}
}
