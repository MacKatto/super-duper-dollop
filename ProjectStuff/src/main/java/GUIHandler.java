import javax.swing.*;
import java.awt.*;

public class GUIMainScreen extends JFrame {

    private CardLayout screens;
    private JPanel panel; //holds the cards
    private MainScreenGUI main;
    public GUIMainScreen(){

        //different screens
        main=new MainScreenGUI(this);

        screens=new CardLayout();
        panel=new JPanel(screens);
        panel.add(main, "MAIN");

        screens.show(panel,"MAIN");

        add(panel);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        // setUndecorated(true);
        setLayout(screens);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

}
private void darkModeToggle(){

}

public void main() {
    GUIMainScreen cat= new GUIMainScreen();


   /*  used to look through available fonts
   GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
    String[] fonts = ge.getAvailableFontFamilyNames();
    for (String font : fonts) {
        System.out.println(font);
    }*/

}