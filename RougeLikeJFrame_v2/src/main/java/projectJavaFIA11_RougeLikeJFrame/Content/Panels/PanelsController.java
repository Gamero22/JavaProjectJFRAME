package projectJavaFIA11_RougeLikeJFrame.Content.Panels;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public final class PanelsController {
	private static PanelsController instance;
	private MainFrame mainFrame;
	private MenuController menuController;
	private SavesController savesController;
	private SettingsController settingsController;
	private CharacterController characterController;
	private GameController gameController;
	
	
	private PanelsController() {
		mainFrame = new MainFrame();
		
		menuController = new MenuController();
		savesController = new SavesController();
		settingsController = new SettingsController();
		characterController = new CharacterController();
		gameController = new GameController();
		
		mainFrame.setVisible(true);
		mainFrame.setPanel(menuController.menuGui);
		
	}
	
	//Singleton method. Sets PanelsController class to Singleton
	public static PanelsController getInstance() {
		if(instance == null) {
			instance = new PanelsController();
		}
		
		return instance;
	}
	
	
	
	
	
	
	
	//Controller for Saves UI
	private final class SavesController{
		private LoadSave loadGui;
		
		private SavesController() {
			loadGui = new LoadSave();
		}
		
		
	}
	
	
	//Controller for Menu UI
	private final class MenuController{
		private MainMenu menuGui;
		
		private MenuController() {
			 menuGui = new MainMenu();
			 
			 menuGui.getbtnGoToCharSelect().addMouseListener(new MouseAdapter() {
					public void mouseClicked(MouseEvent e) {
						mainFrame.getContentPane().setVisible(false);
						mainFrame.setPanel(characterController.selectionGui.getPanel());
						mainFrame.getContentPane().setVisible(true);
					}
			});
			 
			menuGui.getbtnLoadSavedGame().addMouseListener(new MouseAdapter() {
				public void mouseClicked(MouseEvent e) {
					mainFrame.getContentPane().setVisible(false);
					mainFrame.setPanel(savesController.loadGui.getPanel());
					mainFrame.getContentPane().setVisible(true);
				}
			});
			
			menuGui.getbtnGoToSettings().addMouseListener(new MouseAdapter() {
				public void mouseClicked(MouseEvent e) {
					mainFrame.getContentPane().setVisible(false);
					mainFrame.setPanel(settingsController.settingsGui.getPanel());
					mainFrame.getContentPane().setVisible(true);
				}
			});				
			
			menuGui.getbtnCloseGame().addMouseListener(new MouseAdapter() {
				public void mouseClicked(MouseEvent e) {
					//
				}
			});
		}
	}
	
	
	//Controller for Settings UI
	private final class SettingsController{
		private ChangeSettings settingsGui;
		
		private SettingsController() {
			settingsGui = new ChangeSettings();
		}
	}
	
	//Controller for Selection UI
	private final class CharacterController{
		private CharacterSelection selectionGui;
		
		private CharacterController() {
			selectionGui = new CharacterSelection();
			
			selectionGui.getBtnGoToMainMenu().addMouseListener(new MouseAdapter() {
				public void mouseClicked(MouseEvent e) {
					mainFrame.getContentPane().setVisible(false);
					mainFrame.setPanel(menuController.menuGui);
					mainFrame.getContentPane().setVisible(true);
				}
			});
		}
	}
	
	//Controller for Game UI
	private final class GameController{
		private GameMain gameGui;
		
		private GameController(){
			gameGui = new GameMain();
		}
	}
	
	
}
