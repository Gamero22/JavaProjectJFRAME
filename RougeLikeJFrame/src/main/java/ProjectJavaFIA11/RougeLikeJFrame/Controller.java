package ProjectJavaFIA11.RougeLikeJFrame;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Controller {
	public Controller(){
		MainFrame gui = new MainFrame();
		gui.setVisible(true);
		
		gui.getbtnGoToCharSelect().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				
			}
		});
		
		gui.getbtnLoadSavedGame().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				
			}
		});
		
		gui.getbtnGoToSettings().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				
			}
		});
		
		gui.getbtnCloseGame().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				
			}
		});
		
		
		
	}
}
