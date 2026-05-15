package 主程序;


import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class LoginJFrame extends JFrame implements MouseListener {


    String [][]userdata=new String[100][3];
    JButton loginButton=new JButton();
    JButton registerButton=new JButton();
    JTextField usernameinput=new JTextField();
    JTextField passwordinput=new JTextField();

    int number=0;
    //游戏登录界面
    public LoginJFrame(){
        initJFrame();
        initImgae();
        readuserdata();


    }
    private void initJFrame(){
        this.setSize(500 ,379);

        this.setTitle("中国象棋登录界面");

        this.setAlwaysOnTop(true);

        this.setLocationRelativeTo(null);

        this.setDefaultCloseOperation(3);

        this.setLayout(null);

        this.setVisible(true);



    }
    private void initImgae(){
        this.getContentPane().removeAll();



        JLabel username=new JLabel(new ImageIcon("中国象棋素材\\登录画面\\用户名.png"));
        username.setBounds(70 ,140,72,25);
        this.getContentPane().add(username);


        JLabel password=new JLabel(new ImageIcon("中国象棋素材\\登录画面\\密码.png"));
        password.setBounds(90 ,190,50,25);
        this.getContentPane().add(password);





        loginButton.setBounds(100 ,270,128,47);
        loginButton.setIcon((new ImageIcon("中国象棋素材\\登录画面\\登录按钮.png")));
        loginButton.addMouseListener(this);
        loginButton.setBorderPainted(false);
        loginButton.setContentAreaFilled(false);
        this.getContentPane().add(loginButton);


        registerButton.setBounds(250 ,270,128,47);
        registerButton.setIcon(new ImageIcon("中国象棋素材\\登录画面\\注册按钮.png"));
        registerButton.addMouseListener(this);
        registerButton.setBorderPainted(false);
        //去除按钮的背景
        registerButton.setContentAreaFilled(false);
        this.getContentPane().add(registerButton);


        usernameinput.setBounds(150,140,200,30);
        this.getContentPane().add(usernameinput);


        passwordinput.setBounds(150,190,200,30);
        this.getContentPane().add(passwordinput);




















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
    public boolean contains(String name,String password){
        for (int i = 0; i < number; i++) {
            if(userdata[i][0].equals(name) && userdata[i][1].equals(password)){
                return true;


            }
        }

        return false;

    }


    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource()==loginButton) {
          //  System.out.println("点击了登录按钮");
            String usernameInput = usernameinput.getText();   //用户输入的用户名
            String passwordInput = passwordinput.getText();   //用户输入的密码



            //System.out.println("用户输入的用户名为" + usernameInput);
            //System.out.println("用户输入的密码为"+ passwordInput);

            if(contains(usernameInput,passwordInput)){
              //  System.out.println("登录成功");
                this.setVisible(false);
                new chooseJFrame(usernameInput);



            }
            else if (usernameInput.length()==0 || passwordInput.length()==0) {
                showDialog("用户名或者密码不能为空");

            }
            else {
                showDialog("用户名或者密码错误");




            }
        }
        else if (e.getSource() == registerButton) {
            //System.out.println("点击了注册按钮");
            new RegisterJFrame();
            this.setVisible(false);
        }

    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getSource() == loginButton) {
            loginButton.setIcon(new ImageIcon("中国象棋素材\\登录画面\\登录按下.png"));
        } else if (e.getSource() == registerButton) {
            registerButton.setIcon(new ImageIcon("中国象棋素材\\登录画面\\注册按下.png"));
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.getSource() == loginButton) {
            loginButton.setIcon(new ImageIcon("中国象棋素材\\登录画面\\登录按钮.png"));
        } else if (e.getSource() == registerButton) {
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
