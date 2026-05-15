package 主程序;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class RegisterJFrame extends JFrame implements ActionListener , MouseListener {

    JTextField usernameinput=new JTextField();
    JTextField passwordinput=new JTextField();
    JTextField passwordagaininput=new JTextField();
    String newuser;
    String newuserpassword;
    String newuserpasswordagain;
    JButton registerButton=new JButton();
    String [][]userdata=new String[100][3];
    JButton back=new JButton(new ImageIcon("中国象棋素材\\注册画面\\返回按钮图片.png"));
    int number=0;
    public RegisterJFrame(){
        readuserdata();
        initJFrame();
        initImage();

    }
    public void initJFrame(){
        this.setSize(500,379);

        this.setTitle("中国象棋注册界面");

        this.setAlwaysOnTop(true);

        this.setLocationRelativeTo(null);

        this.setDefaultCloseOperation(3);

        this.setLayout(null);

        this.setVisible(true);




    }
    public void initImage(){

        usernameinput.setBounds(150,120,200,30);
        this.getContentPane().add(usernameinput);

        passwordinput.setBounds(150,170,200,30);
        this.getContentPane().add(passwordinput);

        passwordagaininput.setBounds(150,220,200,30);
        this.getContentPane().add(passwordagaininput);

        registerButton.setIcon(new ImageIcon("中国象棋素材\\注册画面\\注册按钮.png"));
        registerButton.setBounds(180,275,128,47);
        registerButton.addMouseListener(this);
        registerButton.setBorderPainted(false);
        //去除按钮的背景
        registerButton.setContentAreaFilled(false);
        this.getContentPane().add(registerButton);

        back.setBounds(10,10,42,42);
        back.addMouseListener(this);
        back.setBorderPainted(false);
        back.setContentAreaFilled(false);
        this.getContentPane().add(back);



        JLabel username=new JLabel(new ImageIcon("中国象棋素材\\登录画面\\用户名.png"));
        username.setBounds(70 ,120,72,25);
        this.getContentPane().add(username);

        JLabel password=new JLabel(new ImageIcon("中国象棋素材\\登录画面\\密码.png"));
        password.setBounds(90 ,170,50,25);
        this.getContentPane().add(password);

        JLabel passwordagain=new JLabel(new ImageIcon("中国象棋素材\\注册画面\\再次输入密码.png"));
        passwordagain.setBounds(0 ,220,160,25);
        this.getContentPane().add(passwordagain);










        ImageIcon bg=new ImageIcon("中国象棋素材\\登录画面\\中国象棋登录界面背景.png");
        JLabel background=new JLabel(bg);
        background.setBounds(0,0,500,379);
        this.getContentPane().add(background);
        this.getContentPane().repaint();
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
    public void register(){
        File file=new File("src\\主程序\\用户信息.txt");
        FileWriter fileWriter= null;
        try {
            fileWriter = new FileWriter(file,true);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            fileWriter.write(newuser+" ");
            fileWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            fileWriter.write(newuserpassword+" ");
            fileWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            fileWriter.write(0+"\n ");
            fileWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        showDialog("注册成功");
        this.setVisible(false);
        new LoginJFrame();

    }
    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == registerButton) {
            newuser=usernameinput.getText();
            newuserpassword=passwordinput.getText();
            newuserpasswordagain=passwordagaininput.getText();
            if(contains(newuser)){
                showDialog("用户名已经存在");
            } else if (newuser.length()==0 || newuserpassword.length()==0 ||newuserpasswordagain.length()==0) {
                showDialog("用户名或者密码不能为空");

            } else if (!(newuserpassword.equals(newuserpasswordagain))) {
                System.out.println(newuserpassword);
                System.out.println(newuserpasswordagain);
                showDialog("两次输入的密码不一致");
            } else if (newuser.length() >= 15) {
                showDialog("用户名过长");
            }
            else {
                register();
            }
        } else if (e.getSource() == back) {
            new LoginJFrame();
            this.setVisible(false);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getSource() == registerButton) {
            registerButton.setIcon(new ImageIcon("中国象棋素材\\登录画面\\注册按下.png"));
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.getSource() == registerButton) {
            registerButton.setIcon(new ImageIcon("中国象棋素材\\登录画面\\注册按钮.png"));
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
