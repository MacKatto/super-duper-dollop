import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class MainScreenGUI extends JPanel implements ActionListener {

    private BoxLayout middleLayout;
    private JPanel middle;
    private JButton tmp1, tmp2;

    public MainScreenGUI(JFrame hi){

        definitions();


        setLayout(new BorderLayout());
        add(middle,BorderLayout.CENTER);

        setVisible(true);
    }
    private void definitions(){

        middle=new JPanel();

        middleLayout= new BoxLayout(middle,BoxLayout.Y_AXIS );
        middle.setLayout(middleLayout);
        tmp1= createButton("Start (1)", KeyEvent.VK_1);
        tmp2=createButton("Setting (2)",KeyEvent.VK_2);

        tmp1.setAlignmentX(Component.CENTER_ALIGNMENT);
        tmp2.setAlignmentX(Component.CENTER_ALIGNMENT);

        middle.add(Box.createVerticalGlue());
        middle.add(tmp1);
        middle.add(tmp2);
        middle.add(Box.createVerticalGlue());


    }

    private JButton createButton(String name, int mnemonic){
        JButton button=new JButton(name);
        button.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(mnemonic, 0), "doSomething");
        button.getActionMap().put("doSomething", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {button.doClick();}
        });
        button.addActionListener(this);
        button.setBorderPainted(true);
        button.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        button.setPreferredSize(new Dimension(400,200));


        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            if (e.getSource()==tmp1){
                //do something here
                IO.println("hi");
            }

        revalidate();repaint();
    }
}
