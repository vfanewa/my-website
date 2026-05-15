package 主程序;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class chooseJFrame extends JFrame implements MouseListener {
    String username;
    String opponentname;
    String [][]userdata=new String[100][3];
    JButton back=new JButton(new ImageIcon("中国象棋素材\\注册画面\\返回按钮图片.png"));
    JButton startgame=new JButton(new ImageIcon("中国象棋素材\\注册画面\\开始游戏按钮.jpg"));
    JTextField opponent=new JTextField();
    public chooseJFrame(String username){
        this.username=username;
        readuserdata();
        initJFrame();
        initImage();



    }
    int number=0;

    private void initJFrame(){
        this.setSize(500 ,379);

        this.setTitle("中国象棋登录界面");

        this.setAlwaysOnTop(true);

        this.setLocationRelativeTo(null);

        this.setDefaultCloseOperation(3);

        this.setLayout(null);

        this.setVisible(true);



    }
    public void showDialog(String s){
        JDialog jDialog=new JDialog();
        jDialog.setSize(200,150);
        jDialog.setAlwaysOnTop(true);
        jDialog.setLocationRelativeTo(null);
        jDialog.setModal(true);
        JLabel warning=new JLabel(s) ;
        warning.setBounds(0,0,200,150);
        jDialog.getContentPane().add(warning);
        jDialog.setVisible(true);



    }
    public void readuserdata(){
        File file=new File("src\\主程序\\用户信息.txt");
        Scanner input= null;
        try {
            input = new Scanner(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        while (input.hasNext()){
            userdata[number][0]=input.next();
            userdata[number][1]=input.next();
            userdata[number][2]=input.next();
            number++;


        }
        for (int i = 0; i < number; i++) {
            for (int j = 0; j < number - i-1; j++) {
                int u1=Integer.parseInt(userdata[j][2]);
                int u2=Integer.parseInt(userdata[j+1][2]);
                if(u1<u2){
                    String []s=userdata[j];
                    userdata[j]=userdata[j+1];
                    userdata[j+1]=s;
                }
            }
        }
/*
        for (int j = 0; j < number; j++) {
            System.out.print(userdata[j][0]+" ");
            System.out.print(userdata[j][1]+" ");
            System.out.println(userdata[j][2]);

        }



 */




    }
    public boolean contains(String name){
        for (int i = 0; i < number; i++) {
            if(userdata[i][0].equals(name)){
                return true;
            }
        }
        return false;
    }
    public void initImage(){


        JLabel jLabel = new JLabel("<html><div style='font-size: 30pt; color: white;'>请输入你的对手用户名");
        jLabel.setBounds(80,70,350,80);
        this.getContentPane().add(jLabel);

        opponent.setBounds(80,150,300,30);

        this.getContentPane().add(opponent);



        startgame.setBounds(170,220,128,55);
        startgame.addMouseListener(this);
        startgame.setBorderPainted(false);
        startgame.setContentAreaFilled(false);
        this.getContentPane().add(startgame);


        back.setBounds(10,10,42,42);
        back.addMouseListener(this);
        back.setBorderPainted(false);
        back.setContentAreaFilled(false);
        this.getContentPane().add(back);

        ImageIcon bg=new ImageIcon("中国象棋素材\\登录画面\\中国象棋登录界面背景.png");
        JLabel background=new JLabel(bg);
        background.setBounds(0,0,500,379);
        this.getContentPane().add(background);
        this.getContentPane().repaint();



        this.setSize(500,379);
        this.setAlwaysOnTop(true);



        this.setLocationRelativeTo(null);

        this.setVisible(true);


    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource()==startgame){
            opponentname=opponent.getText();
            if(contains(opponentname) && !opponentname.equals(username)){
                new GameJFrame(username,opponentname);
                this.setVisible(false);
            } else if (opponentname.equals(username)) {
                showDialog("对手不能是自己");

            } else if (opponentname.length() == 0) {
                showDialog("用户名不能为空");
            }
            else {
                showDialog(" 用户名不存在");
            }

        } else if (e.getSource() == back) {
            new LoginJFrame();
        }

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
