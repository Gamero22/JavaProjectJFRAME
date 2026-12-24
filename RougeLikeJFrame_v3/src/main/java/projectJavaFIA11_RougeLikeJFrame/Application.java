package projectJavaFIA11_RougeLikeJFrame;

import projectJavaFIA11_RougeLikeJFrame.Content.Items.TestSword;

public class Application {

    public static void main(String[] args) {
    	Controller controller = new Controller();
    	TestSword testsword = new TestSword();
    	System.out.print(testsword.getRarety()+","+testsword.getDamage()+","+testsword.getDamageType()+","+testsword.getArmorType());
    }
}