package Test;

import javax.swing.*;

public class ButtonTest {


    public static void main(String[] args) {
        JFrame jFrame=new JFrame();

        JButton []buttons=new JButton[10];
        for (int i = 0; i < 10; i++) {
            buttons[i]=new JButton("i");
            buttons[i].setBounds(30*i+50,100,20,20);

            jFrame.getContentPane().add(buttons[i]);
        }
        jFrame.setSize(1300,1300);
        jFrame.setLocationRelativeTo(null);
        jFrame.setLayout(null);
        jFrame.setVisible(true);

    }
}
