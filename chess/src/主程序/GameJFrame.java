package 主程序;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;


public class GameJFrame extends JFrame implements KeyListener, MouseListener , ActionListener {

    //棋子编号 0--黑色兵  1--黑色兵  2--黑色兵  3--黑色兵  4--黑色兵
    //       5--黑色炮  6--黑色炮
    //       7--黑色车  8--黑色车
    //       9--黑色马  10--黑色马
    //       11--黑色象 12--黑色象
    //       13--黑色士 14--黑色士
    //       15--黑色帅
    //棋子编号 16--红色兵  17--红色兵  18--红色兵  19--红色兵  20--红色兵
    //       21--红色炮  22--红色炮
    //       23--红色车  24--红色车
    //       25--红色马  26--红色马
    //       27--红色象 28--红色象
    //       29--红色士 30--红色士
    //       31--红色帅
    //创建棋子对象数组
    String redplayer;
    String blackplayer;
    ChessPieces []chessPieces=new ChessPieces[32];      //用于储存32个棋子对象

    //创建移动按钮数组
    JButton []moveButton=new JButton[90];

    //创建菜单
    JMenu rules=new JMenu("中国象棋规则");

    //创建菜单选项
    JMenuItem generalrule=new JMenuItem("总规则");
    JMenuItem cannonrule=new JMenuItem("炮的行走规则");
    JMenuItem carrule=new JMenuItem("车的行走规则");
    JMenuItem elephantrule=new JMenuItem("象的行走规则");
    JMenuItem guardrule=new JMenuItem("士的行走规则");
    JMenuItem houserule=new JMenuItem("马的行走规则");
    JMenuItem kingrule=new JMenuItem("将的行走规则");
    JMenuItem soldierrule=new JMenuItem("兵的行走规则");
    JMenuItem replayItem=new JMenuItem("重新游戏");
    JMenuItem reloginItem=new JMenuItem("重新登录");
    JMenuItem closeItem=new JMenuItem("关闭游戏 ");
    JMenuItem accountItem=new JMenuItem("开发者");
    String [][]userdata=new String[100][3];

    int step=0;                       //用于记录当前是哪方执棋
    JLabel jLabelstep=new JLabel("<html><div style='font-size: 19pt;'>步数:"+step);
    JLabel state=new JLabel("<html><div style='font-size: 19pt;'>状态:红方执子");
    boolean isgameover=false;

    //用于记录上一次点击的棋子编号
    int k=0;
    //初始棋子位置
    int [][]initchessLocation={{0,0,3},{0,2,3},{0,4,3},{0,6,3},{0,8,3},{0,1,2},{0,7,2},{0,0,0},{0,8,0},{0,1,0},{0,7,0},
            {0,2,0},{0,6,0},{0,3,0},{0,5,0},{0,4,0},{1,0,6},{1,2,6},{1,4,6},{1,6,6},{1,8,6},{1,1,7},{1,7,7},
            {1,0,9},{1,8,9},{1,1,9},{1,7,9},{1,2,9},{1,6,9},{1,3,9},{1,5,9},{1,4,9}};

    //棋子位置的数组  0是棋子编号 1是棋子的列坐标  2是棋子行坐标
    int [][]chessLocation={{0,0,3},{1,2,3},{2,4,3},{3,6,3},{4,8,3},{5,1,2},{6,7,2},{7,0,0},{8,8,0},{9,1,0},{10,7,0},
            {11,2,0},{12,6,0},{13,3,0},{14,5,0},{15,4,0},{16,0,6},{17,2,6},{18,4,6},{19,6,6},{20,8,6},{21,1,7},{22,7,7},
            {23,0,9},{24,8,9},{25,1,9},{26,7,9},{27,2,9},{28,6,9},{29,3,9},{30,5,9},{31,4,9}};
    int number=0;
    //用于生成棋子可移动的范围
    boolean [][]pace=new boolean[10][9];

    public GameJFrame(String redplayer,String blackplayer){
        this.redplayer=redplayer;
        this.blackplayer=blackplayer;
        readuserdata();
        initmovebutton();
        initJMenuBar();
        initJFrame();
        initimage();


    }

    private void initJMenuBar() {

        //加载菜单栏
        JMenuBar jMenuBar=new JMenuBar();

        JMenu functionJMenu=new JMenu("功能");
        JMenu aboutusJMenu=new JMenu("关于我们 ");




        functionJMenu.add(rules);
        functionJMenu.add(replayItem);
        functionJMenu.add(reloginItem);
        functionJMenu.add(closeItem);

        rules.add(generalrule);
        rules.add(soldierrule);
        rules.add(cannonrule);
        rules.add(carrule);
        rules.add(houserule);
        rules.add(elephantrule);
        rules.add(guardrule);
        rules.add(kingrule);





        aboutusJMenu.add(accountItem);
        rules.addActionListener(this);

        replayItem.addActionListener(this);
        reloginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accountItem.addActionListener(this);
        generalrule.addActionListener(this);
        kingrule.addActionListener(this);
        soldierrule.addActionListener(this);
        houserule.addActionListener(this);
        cannonrule.addActionListener(this);
        elephantrule.addActionListener(this);
        guardrule.addActionListener(this);
        carrule.addActionListener(this);






        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutusJMenu);

        this.setJMenuBar(jMenuBar);
    }

    public void initmovebutton(){
        //初始化移动按钮的数组


        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 9; j++) {
                pace[i][j]=false;

                moveButton[i*9+j]=new JButton();

                moveButton[i*9+j].setBounds(170+73*j,130+74*i,20,20);
                moveButton[i*9+j].setVisible(pace[i][j]);
                moveButton[i*9+j].addMouseListener(this);
                this.getContentPane().add(moveButton[i*9+j]);
                this.getContentPane().repaint();



            }
        }



    }

    public void resetpace(){
        //重新初始化pace
        for (int i = 0; i <10 ; i++) {
            for (int j = 0; j < 9; j++) {
                pace[i][j]=false;
            }

        }
    }

    public void loadmovebutton(){
       // 加载点击的棋子可行走的位置的按钮
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 9; j++) {

                moveButton[i*9+j].setVisible(pace[i][j]);

                this.getContentPane().repaint();



            }
        }



    }

    public int isinthisposition(int col,int row){
        //判断此位置是否有棋子，有则返回棋子编号，无则返回-1

        for (int i = 0; i < 32; i++) {
            if(chessLocation[i][1]==col && chessLocation[i][2]==row){
                return i;

            }
        }
        return -1;



    }

    private void initJFrame() {

        //加载主界面
        this.setSize(1300,1200);

        this.setAlwaysOnTop(true);

        this.setLocationRelativeTo(null);

        this.setTitle("中国象棋单机版");

        this.setDefaultCloseOperation(3);

        this.setLayout(null);

        this.setVisible(true);



    }

    private void initimage() {






        //加载当前对局的玩家啊和步数还有哪方执子

        jLabelstep.setBounds(900,100,100,20);
        this.getContentPane().add(jLabelstep);
        state.setBounds(900,130,160,20);
        this.getContentPane().add(state);
       // String space="&nbsp;"+"&nbsp;"+"&nbsp;"+"&nbsp;"+"&nbsp;"+"&nbsp;"+"&nbsp;"+"&nbsp;";
        JLabel red=new JLabel("<html><div style='font-size: 19pt;'>"+"红方玩家:"+redplayer);
        JLabel black=new JLabel("<html><div style='font-size: 19pt;'>"+"黑方玩家:"+blackplayer);
        red.setBounds(900,155,256,30);
        black.setBounds(900,180,256,30);
        this.getContentPane().add(black);
        this.getContentPane().add(red);

        //加载排行榜的信息
        JLabel first=new JLabel("<html><div style='font-size: 19pt;'>"+"用户:"+userdata[0][0]);

        JLabel second=new JLabel("<html><div style='font-size: 19pt;'>"+"用户:"+userdata[1][0]);
        JLabel third=new JLabel("<html><div style='font-size: 19pt;'>"+"用户:"+userdata[2][0]);
        JLabel fourth=new JLabel("<html><div style='font-size: 19pt;'>"+"用户:"+userdata[3][0]);
        JLabel fifth=new JLabel("<html><div style='font-size: 19pt;'>"+"用户:"+userdata[4][0]);
        JLabel firstscore=new JLabel("<html><div style='font-size: 19pt;'>"+"分数:"+userdata[0][2]);
        JLabel secondscore=new JLabel("<html><div style='font-size: 19pt;'>"+"分数:"+userdata[1][2]);
        JLabel thirdscore=new JLabel("<html><div style='font-size: 19pt;'>"+"分数:"+userdata[2][2]);
        JLabel fourthscore=new JLabel("<html><div style='font-size: 19pt;'>"+"分数:"+userdata[3][2]);
        JLabel fifthscore=new JLabel("<html><div style='font-size: 19pt;'>"+"分数:"+userdata[4][2]);
        first.setBounds(980,378,256,30);
        firstscore.setBounds(1130,378,256,30);
        second.setBounds(980,448,256,30);
        secondscore.setBounds(1130,448,256,30);
        third.setBounds(980,520,256,30);
        thirdscore.setBounds(1130,520,256,30);
        fourth.setBounds(980,585,256,30);
        fourthscore.setBounds(1130,585,256,30);
        fifth.setBounds(980,652,256,30);
        fifthscore.setBounds(1130,652,256,30);

        this.getContentPane().add(first);
        this.getContentPane().add(firstscore);
        this.getContentPane().add(second);
        this.getContentPane().add(secondscore);
        this.getContentPane().add(third);
        this.getContentPane().add(thirdscore);
        this.getContentPane().add(fourth);
        this.getContentPane().add(fourthscore);
        this.getContentPane().add(fifth);
        this.getContentPane().add(fifthscore);


        //加载棋子
        setchess();

        //加载棋盘
        ImageIcon bg=new ImageIcon("中国象棋素材\\棋子和棋盘\\棋盘图片.png");
        JLabel background=new JLabel(bg);
        background.setBounds(40,30,864,882);
        this.getContentPane().add(background);
        JLabel sortlistpicture=new JLabel(new ImageIcon("中国象棋素材\\棋子和棋盘\\排行榜图片.jpg"));
        sortlistpicture.setBounds(890,220,350,505);
        this.getContentPane().add(sortlistpicture);
        this.getContentPane().repaint();







    }


    public void setchess(){  //加载棋子

        //顶格坐标 142 107
        for (int i = 0; i < 32; i++) {
            chessPieces[i]=new ChessPieces(143+74*initchessLocation[i][1],107+73*initchessLocation[i][2],"中国象棋素材\\棋子和棋盘\\棋子图片"+i+".png");
            chessPieces[i].button.addMouseListener(this);
            //JLabel chesspiece=new JLabel(new ImageIcon("中国象棋素材\\棋子和棋盘\\棋子图片"+i+".png"));
           // chesspiece.setBounds(143+74*chessLocation[i][1],107+73*chessLocation[i][2],65,65);
            //chessPieces[i].button.setBounds(143+74*chessLocation[i][1],107+73*chessLocation[i][2],65,65);
            this.getContentPane().add(chessPieces[i].getButton());
        }




    }

    public void move(int label){
        switch (label){
            case 0, 1, 2, 3, 4: //黑色兵的行为逻辑
                if(chessLocation[label][2]<=4 ){
                    if(isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)==-1 ||isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)>15){
                        pace[chessLocation[label][2]+1][chessLocation[label][1]]=true;
                    }


                }
                else if (chessLocation[label][2] > 4) {
                    if(chessLocation[label][1]>0) {
                        if(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])==-1 ||isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])>15){
                            pace[chessLocation[label][2]][chessLocation[label][1]-1]=true;
                        }


                    }

                    if (chessLocation[label][1]<8){
                        if(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])==-1 ||isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])>15){
                            pace[chessLocation[label][2]][chessLocation[label][1]+1]=true;
                        }


                    }
                    if(chessLocation[label][2]<9){
                        if(isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)==-1 ||isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)>15){
                            pace[chessLocation[label][2]+1][chessLocation[label][1]]=true;
                        }

                    }

                }
                break;
            case 16,17,18,19,20:  //红色兵的行为逻辑
                if(chessLocation[label][2]>4){
                    if(isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)==-1 ||isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)<=15){
                        pace[chessLocation[label][2]-1][chessLocation[label][1]]=true;
                    }
                    //pace[chessLocation[label][2]-1][chessLocation[label][1]]=true;

                }
                else if (chessLocation[label][2] <= 4) {
                    if(chessLocation[label][1]>0) {
                        if(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])==-1 ||isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])<=15){
                            pace[chessLocation[label][2]][chessLocation[label][1]-1]=true;
                        }
                        //pace[chessLocation[label][2]][chessLocation[label][1]-1]=true;
                    }

                    if (chessLocation[label][1]<8){
                        if(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])==-1 ||isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])<=15){
                            pace[chessLocation[label][2]][chessLocation[label][1]+1]=true;
                        }
                        //pace[chessLocation[label][2]][chessLocation[label][1]+1]=true;

                    }
                    if(chessLocation[label][2]>0){
                        if(isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)==-1 ||isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)<=15){
                            pace[chessLocation[label][2]-1][chessLocation[label][1]]=true;
                        }
                       // pace[chessLocation[label][2]-1][chessLocation[label][1]]=true;
                    }

                }
                break;
            case 5,6,21,22: {   //黑色红色炮的行为逻辑
                int mountain=0;
                for (int i = chessLocation[label][2]-1; i >= 0; i--) {//  上方
                    //System.out.println(i);

                    if (isinthisposition(chessLocation[label][1],i) == -1) {
                        pace[i][chessLocation[label][1]] = true;
                        //System.out.println(chessLocation[label][i]+" "+chessLocation[label][1]);

                    }
                    else {
                        mountain=i;
                        break;
                    }

                }
                for (int i = mountain-1; i >=0; i--) {
                    if(isinthisposition(chessLocation[label][1],i)==-1){
                        continue;
                    }
                    if((isinthisposition(chessLocation[label][1],i)<=15 && label<=15)||(isinthisposition(chessLocation[label][1],i)>15 && label>15)){
                        break;
                    }
                    if((isinthisposition(chessLocation[label][1],i)<=15 && label>15) ||(isinthisposition(chessLocation[label][1],i)>15 && label<=15)){
                        pace[i][chessLocation[label][1]] = true;
                        break;
                    }

                }
                mountain=9;

                for (int i = chessLocation[label][2]+1; i <=9; i++) {//下方
                    //System.out.println(i);

                    if (isinthisposition(chessLocation[label][1],i) == -1) {
                        pace[i][chessLocation[label][1]] = true;
                        //System.out.println(i+" "+chessLocation[label][1]);

                    }
                    else{
                        mountain=i;
                        break;
                    }


                }
                for (int i = mountain+1; i <=9; i++) {
                    if(isinthisposition(chessLocation[label][1],i)==-1){
                        continue;
                    }
                    if((isinthisposition(chessLocation[label][1],i)<=15 && label<=15)||(isinthisposition(chessLocation[label][1],i)>15 && label>15)){
                        break;
                    }
                    if((isinthisposition(chessLocation[label][1],i)<=15 && label>15) ||(isinthisposition(chessLocation[label][1],i)>15 && label<=15)){
                        pace[i][chessLocation[label][1]] = true;
                        break;
                    }

                }
                mountain=0;
                for (int i = chessLocation[label][1]-1; i >=0; i--) {  //左方
                    //System.out.println(i);

                    if (isinthisposition(i,chessLocation[label][2]) == -1) {
                        pace[chessLocation[label][2]][i] = true;
                        //System.out.println(i+" "+chessLocation[label][1]);

                    }
                    else{
                        mountain=i;
                        break;
                    }


                }
                for (int i = mountain-1; i >=0; i--) {
                    if(isinthisposition(i,chessLocation[label][2])==-1){
                        continue;
                    }
                    if((isinthisposition(i,chessLocation[label][2])<=15 && label<=15)||(isinthisposition(i,chessLocation[label][2])>15 && label>15)){
                        break;
                    }
                    if((isinthisposition(i,chessLocation[label][2])<=15 && label>15) ||(isinthisposition(i,chessLocation[label][2])>15 && label<=15)){
                        pace[chessLocation[label][2]][i] = true;
                        break;
                    }

                }
                mountain=8;
                for (int i = chessLocation[label][1]+1; i <=8; i++) {  //右方
                    //System.out.println(i);

                    if (isinthisposition(i,chessLocation[label][2]) == -1) {
                        pace[chessLocation[label][2]][i] = true;
                        //System.out.println(i+" "+chessLocation[label][1]);

                    }
                    else{
                        mountain=i;
                        break;
                    }


                }
                for (int i = mountain+1; i <=8; i++) {
                    if(isinthisposition(i,chessLocation[label][2])==-1){
                        continue;
                    }
                    if((isinthisposition(i,chessLocation[label][2])<=15 && label<=15)||(isinthisposition(i,chessLocation[label][2])>15 && label>15)){
                        break;
                    }
                    if((isinthisposition(i,chessLocation[label][2])<=15 && label>15) ||(isinthisposition(i,chessLocation[label][2])>15 && label<=15)){
                        pace[chessLocation[label][2]][i] = true;
                        break;
                    }

                }

                break;
            }
            case 7,8,23,24:{   //黑色红色车的行为逻辑
                for (int i = chessLocation[label][2]-1; i >= 0; i--) {
                    //System.out.println(i);

                    if (isinthisposition(chessLocation[label][1],i) == -1 ) {
                        pace[i][chessLocation[label][1]] = true;
                        //System.out.println(chessLocation[label][i]+" "+chessLocation[label][1]);

                    }
                    else if ((isinthisposition(chessLocation[label][1], i) > 15 && label <= 15) || (isinthisposition(chessLocation[label][1], i) <=15 && label > 15)) {
                        pace[i][chessLocation[label][1]] = true;
                        break;


                    }
                    else {
                        break;
                    }

                }
                for (int i = chessLocation[label][2]+1; i <=9; i++) {
                    //System.out.println(i);

                    if (isinthisposition(chessLocation[label][1],i) == -1) {
                        pace[i][chessLocation[label][1]] = true;
                        //System.out.println(i+" "+chessLocation[label][1]);

                    }
                    else if ((isinthisposition(chessLocation[label][1], i) > 15 && label <= 15) || (isinthisposition(chessLocation[label][1], i) <=15 && label > 15)) {
                        pace[i][chessLocation[label][1]] = true;
                        break;


                    }
                    else{
                        break;
                    }


                }
                for (int i = chessLocation[label][1]-1; i >=0; i--) {
                    //System.out.println(i);

                    if (isinthisposition(i,chessLocation[label][2]) == -1) {
                        pace[chessLocation[label][2]][i] = true;
                        //System.out.println(i+" "+chessLocation[label][1]);

                    }
                    else if ((isinthisposition(i,chessLocation[label][2]) > 15 && label <= 15) || (isinthisposition(i,chessLocation[label][2]) <=15 && label > 15)) {
                        pace[chessLocation[label][2]][i] = true;
                        break;


                    }
                    else{
                        break;
                    }


                }
                for (int i = chessLocation[label][1]+1; i <=8; i++) {
                    //System.out.println(i);

                    if (isinthisposition(i,chessLocation[label][2]) == -1) {
                        pace[chessLocation[label][2]][i] = true;
                        //System.out.println(i+" "+chessLocation[label][1]);

                    }
                    else if ((isinthisposition(i,chessLocation[label][2]) > 15 && label <= 15) || (isinthisposition(i,chessLocation[label][2]) <= 15 && label > 15)) {
                        pace[chessLocation[label][2]][i] = true;
                        break;


                    }

                    else{
                        break;
                    }


                }
                //System.out.println();
                break;

            }
            case 9,10,25,26:{     //黑色红色马行为
                if(chessLocation[label][2]>1 &&chessLocation[label][1]>0){  //上左
                    if(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2]-2)==-1 ||((isinthisposition(chessLocation[label][1]-1,chessLocation[label][2]-2)<=15&& label>15 )||(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2]-2)>15&& label<=15 ))){
                        if(isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)==-1){     //是否堵马脚
                            pace[chessLocation[label][2]-2][chessLocation[label][1]-1]=true;
                        }
                    }
                }
                if(chessLocation[label][2]>1 &&chessLocation[label][1]<8){//上右
                    if(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2]-2)==-1 ||((isinthisposition(chessLocation[label][1]+1,chessLocation[label][2]-2)<=15&& label>15 )||(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2]-2)>15&& label<=15 ))){
                        if(isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)==-1){     //是否堵马脚
                            pace[chessLocation[label][2]-2][chessLocation[label][1]+1]=true;
                        }
                    }
                }
                if(chessLocation[label][2]>0 &&chessLocation[label][1]<7){//右上
                    if(isinthisposition(chessLocation[label][1]+2,chessLocation[label][2]-1)==-1 ||((isinthisposition(chessLocation[label][1]+2,chessLocation[label][2]-1)<=15&& label>15 )||(isinthisposition(chessLocation[label][1]+2,chessLocation[label][2]-1)>15&& label<=15 ))){
                        if(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])==-1){     //是否堵马脚
                            pace[chessLocation[label][2]-1][chessLocation[label][1]+2]=true;
                        }
                    }
                }
                if(chessLocation[label][2]<9 &&chessLocation[label][1]<7){//右下
                    if(isinthisposition(chessLocation[label][1]+2,chessLocation[label][2]+1)==-1 ||((isinthisposition(chessLocation[label][1]+2,chessLocation[label][2]+1)<=15&& label>15 )||(isinthisposition(chessLocation[label][1]+2,chessLocation[label][2]+1)>15&& label<=15 ))){
                        if(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])==-1){     //是否堵马脚
                            pace[chessLocation[label][2]+1][chessLocation[label][1]+2]=true;
                        }
                    }
                }
                if(chessLocation[label][2]<8 &&chessLocation[label][1]<8){//下右
                    if(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2]+2)==-1 ||((isinthisposition(chessLocation[label][1]+1,chessLocation[label][2]+2)<=15&& label>15 )||(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2]+2)>15&& label<=15 ))){
                        if(isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)==-1){     //是否堵马脚
                            pace[chessLocation[label][2]+2][chessLocation[label][1]+1]=true;
                        }
                    }
                }
                if(chessLocation[label][2]<8 &&chessLocation[label][1]>0){//下左
                    if(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2]+2)==-1 ||((isinthisposition(chessLocation[label][1]-1,chessLocation[label][2]+2)<=15&& label>15 )||(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2]+2)>15&& label<=15 ))){
                        if(isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)==-1){     //是否堵马脚
                            pace[chessLocation[label][2]+2][chessLocation[label][1]-1]=true;
                        }
                    }
                }
                if(chessLocation[label][2]<9 &&chessLocation[label][1]>1){//左下
                    if(isinthisposition(chessLocation[label][1]-2,chessLocation[label][2]+1)==-1 ||((isinthisposition(chessLocation[label][1]-2,chessLocation[label][2]+1)<=15&& label>15 )||(isinthisposition(chessLocation[label][1]-2,chessLocation[label][2]+1)>15&& label<=15 ))){
                        if(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])==-1){     //是否堵马脚
                            pace[chessLocation[label][2]+1][chessLocation[label][1]-2]=true;
                        }
                    }
                }
                if(chessLocation[label][2]>0 &&chessLocation[label][1]>1){//左上
                    if(isinthisposition(chessLocation[label][1]-2,chessLocation[label][2]-1)==-1 ||((isinthisposition(chessLocation[label][1]-2,chessLocation[label][2]-1)<=15&& label>15 )||(isinthisposition(chessLocation[label][1]-2,chessLocation[label][2]-1)>15&& label<=15 ))){
                        if(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])==-1){     //是否堵马脚
                            pace[chessLocation[label][2]-1][chessLocation[label][1]-2]=true;
                        }
                    }
                }










                break;
            }


            case 11,12:{  //黑色士的行为逻辑
                if(chessLocation[label][1]==0){
                    if((isinthisposition(2,0)==-1 ||isinthisposition(2,0)>15) && isinthisposition(1,1)==-1){
                        pace[0][2]=true;
                    }
                    if((isinthisposition(2,4)==-1 ||isinthisposition(2,4)>15)&& isinthisposition(1,3)==-1){
                        pace[4][2]=true;
                    }

                }
                if(chessLocation[label][1]==2){
                    if(chessLocation[label][2]==0)
                    {
                        if((isinthisposition(4,2)==-1 ||isinthisposition(4,2)>15) && isinthisposition(3,1)==-1){
                            pace[2][4]=true;
                        }
                        if((isinthisposition(0,2)==-1 ||isinthisposition(0,2)>15)&& isinthisposition(1,1)==-1){
                            pace[2][0]=true;
                        }

                    }
                    else {
                        if((isinthisposition(4,2)==-1 ||isinthisposition(4,2)>15) && isinthisposition(3,3)==-1){
                            pace[2][4]=true;
                        }
                        if((isinthisposition(0,2)==-1 ||isinthisposition(0,2)>15)&& isinthisposition(1,3)==-1){
                            pace[2][0]=true;
                        }


                    }



                }
                if(chessLocation[label][1]==4){
                    if((isinthisposition(2,0)==-1 ||isinthisposition(2,0)>15) && isinthisposition(3,1)==-1){
                        pace[0][2]=true;
                    }
                    if((isinthisposition(2,4)==-1 ||isinthisposition(2,4)>15)&& isinthisposition(3,3)==-1){
                        pace[4][2]=true;
                    }
                    if((isinthisposition(6,0)==-1 ||isinthisposition(6,0)>15)&& isinthisposition(5,1)==-1){
                        pace[0][6]=true;
                    }
                    if((isinthisposition(6,4)==-1 ||isinthisposition(6,4)>15)&& isinthisposition(5,3)==-1){
                        pace[4][6]=true;
                    }

                }
                if(chessLocation[label][1]==8){
                    if((isinthisposition(6,0)==-1 ||isinthisposition(6,0)>15) && isinthisposition(7,1)==-1){
                        pace[0][6]=true;
                    }
                    if((isinthisposition(6,4)==-1 ||isinthisposition(6,4)>15)&& isinthisposition(7,3)==-1){
                        pace[4][6]=true;
                    }

                }
                if(chessLocation[label][1]==6){
                    if(chessLocation[label][2]==0)
                    {
                        if((isinthisposition(4,2)==-1 ||isinthisposition(4,2)>15) && isinthisposition(5,1)==-1){
                            pace[2][4]=true;
                        }
                        if((isinthisposition(8,2)==-1 ||isinthisposition(8,2)>15)&& isinthisposition(7,1)==-1){
                            pace[2][8]=true;
                        }

                    }
                    else {
                        if((isinthisposition(4,2)==-1 ||isinthisposition(4,2)>15) && isinthisposition(5,3)==-1){
                            pace[2][4]=true;
                        }
                        if((isinthisposition(8,2)==-1 ||isinthisposition(8,2)>15)&& isinthisposition(7,3)==-1){
                            pace[2][8]=true;
                        }


                    }



                }






                break;
            }
            case 13,14:{ //黑色象的行为逻辑
                if(chessLocation[label][1]==5 ||chessLocation[label][1]==3) {

                    if(isinthisposition(4,1)==-1 ||isinthisposition(4,1)>15){
                            pace[1][4]=true;
                    }




                }
                if(chessLocation[label][1]==4){
                    if(isinthisposition(3,0)==-1 ||isinthisposition(3,0)>15){
                        pace[0][3]=true;
                    }
                    if(isinthisposition(3,2)==-1 ||isinthisposition(3,2)>15){
                        pace[2][3]=true;
                    }
                    if(isinthisposition(5,0)==-1 ||isinthisposition(5,0)>15){
                        pace[0][5]=true;
                    }
                    if(isinthisposition(5,2)==-1 ||isinthisposition(5,2)>15){
                        pace[2][5]=true;
                    }
                }






                break;
            }
            case 15:   //黑色将的行为逻辑
                if(chessLocation[label][1]>3) {
                    if(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])==-1 ||isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])>15){
                        pace[chessLocation[label][2]][chessLocation[label][1]-1]=true;
                    }


                }

                if (chessLocation[label][1]<5){
                    if(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])==-1 ||isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])>15){
                        pace[chessLocation[label][2]][chessLocation[label][1]+1]=true;
                    }


                }
                if(chessLocation[label][2]<2){
                    if(isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)==-1 ||isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)>15){
                        pace[chessLocation[label][2]+1][chessLocation[label][1]]=true;
                    }

                }
                if(chessLocation[label][2]>0){
                    if(isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)==-1 || isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)>15){
                        pace[chessLocation[label][2]-1][chessLocation[label][1]]=true;
                    }

                }
                if(chessLocation[label][1]==chessLocation[31][1]){
                    boolean flag=true;
                    for(int i=1+chessLocation[label][2];i<chessLocation[31][2];i++){
                        if(isinthisposition(chessLocation[label][1],i)!=-1){
                            flag=false;
                            break;
                        }

                    }
                    pace[chessLocation[31][2]][chessLocation[31][1]]=flag;

                }

                break;
            case 27,28:{   //红色相的行为逻辑
                if(chessLocation[label][1]==0){
                    if((isinthisposition(2,5)==-1 ||isinthisposition(2,5)<=15) && isinthisposition(1,6)==-1){
                        pace[5][2]=true;
                    }
                    if((isinthisposition(2,9)==-1 ||isinthisposition(2,9)<=15)&& isinthisposition(1,8)==-1){
                        pace[9][2]=true;
                    }

                }
                if(chessLocation[label][1]==2){
                    if(chessLocation[label][2]==5)
                    {
                        if((isinthisposition(4,7)==-1 ||isinthisposition(4,7)<=15) && isinthisposition(3,6)==-1){
                            pace[7][4]=true;
                        }
                        if((isinthisposition(0,2)==-1 ||isinthisposition(0,2)<=15)&& isinthisposition(1,6)==-1){
                            pace[7][0]=true;
                        }

                    }
                    else {
                        if((isinthisposition(4,7)==-1 ||isinthisposition(4,7)<=15) && isinthisposition(3,8)==-1){
                            pace[7][4]=true;
                        }
                        if((isinthisposition(0,7)==-1 ||isinthisposition(0,7)<=15)&& isinthisposition(1,8)==-1){
                            pace[7][0]=true;
                        }


                    }



                }
                if(chessLocation[label][1]==4){
                    if((isinthisposition(2,5)==-1 ||isinthisposition(2,5)<=15) && isinthisposition(3,6)==-1){
                        pace[5][2]=true;
                    }
                    if((isinthisposition(2,9)==-1 ||isinthisposition(2,9)<=15)&& isinthisposition(3,8)==-1){
                        pace[9][2]=true;
                    }
                    if((isinthisposition(6,5)==-1 ||isinthisposition(6,5)<=15)&& isinthisposition(5,6)==-1){
                        pace[5][6]=true;
                    }
                    if((isinthisposition(6,9)==-1 ||isinthisposition(6,9)<=15)&& isinthisposition(5,8)==-1){
                        pace[9][6]=true;
                    }

                }
                if(chessLocation[label][1]==8){
                    if((isinthisposition(6,5)==-1 ||isinthisposition(6,5)<=15) && isinthisposition(7,6)==-1){
                        pace[5][6]=true;
                    }
                    if((isinthisposition(6,9)==-1 ||isinthisposition(6,9)<=15)&& isinthisposition(7,8)==-1){
                        pace[9][6]=true;
                    }

                }
                if(chessLocation[label][1]==6){
                    if(chessLocation[label][2]==5)
                    {
                        if((isinthisposition(4,7)==-1 ||isinthisposition(4,7)<=15) && isinthisposition(5,6)==-1){
                            pace[7][4]=true;
                        }
                        if((isinthisposition(8,7)==-1 ||isinthisposition(8,7)<=15)&& isinthisposition(7,6)==-1){
                            pace[7][8]=true;
                        }

                    }
                    else {
                        if((isinthisposition(4,7)==-1 ||isinthisposition(4,7)<=15) && isinthisposition(5,8)==-1){
                            pace[7][4]=true;
                        }
                        if((isinthisposition(8,7)==-1 ||isinthisposition(8,7)<=15)&& isinthisposition(7,8)==-1){
                            pace[7][8]=true;
                        }


                    }



                }






                break;
            }
            case 29,30:{  //红色士的行为逻辑
                if(chessLocation[label][1]==5 ||chessLocation[label][1]==3) {

                    if(isinthisposition(8,1)==-1 ||isinthisposition(8,1)<=15){
                        pace[8][4]=true;
                    }




                }
                if(chessLocation[label][1]==4){
                    if(isinthisposition(3,7)==-1 ||isinthisposition(3,7)<=15){
                        pace[7][3]=true;
                    }
                    if(isinthisposition(3,9)==-1 ||isinthisposition(3,9)<=15){
                        pace[9][3]=true;
                    }
                    if(isinthisposition(5,7)==-1 ||isinthisposition(5,7)<=15){
                        pace[7][5]=true;
                    }
                    if(isinthisposition(5,9)==-1 ||isinthisposition(5,9)<=15){
                        pace[9][5]=true;
                    }
                }






                break;
            }
            case 31:  //红色帅行为逻辑
                if(chessLocation[label][1]>3) {
                    if(isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])==-1 ||isinthisposition(chessLocation[label][1]-1,chessLocation[label][2])<=15){
                        pace[chessLocation[label][2]][chessLocation[label][1]-1]=true;
                    }


                }

                if (chessLocation[label][1]<5){
                    if(isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])==-1 ||isinthisposition(chessLocation[label][1]+1,chessLocation[label][2])<=15){
                        pace[chessLocation[label][2]][chessLocation[label][1]+1]=true;
                    }


                }
                if(chessLocation[label][2]<9){
                    if(isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)==-1 ||isinthisposition(chessLocation[label][1],chessLocation[label][2]+1)<=15){
                        pace[chessLocation[label][2]+1][chessLocation[label][1]]=true;
                    }

                }
                if(chessLocation[label][2]>7){
                    if(isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)==-1 ||isinthisposition(chessLocation[label][1],chessLocation[label][2]-1)<=15){
                        pace[chessLocation[label][2]-1][chessLocation[label][1]]=true;
                    }

                }
                if(chessLocation[label][1]==chessLocation[15][1]){
                    boolean flag=true;
                    for(int i=chessLocation[label][2]-1;i>chessLocation[15][2];i--){
                        if(isinthisposition(chessLocation[label][1],i)!=-1){
                            flag=false;
                            break;
                        }

                    }
                    pace[chessLocation[15][2]][chessLocation[15][1]]=flag;

                }
                break;















            default: break;
        }




    }
    
    public boolean isGameOver(){
        //用于判断游戏是否结束 step为偶数代表当前为红方在操作，奇数代表黑方
       // System.out.println(step);
        resetpace();
        boolean [][]formerpace=new boolean[10][9];
        if(step%2==1){
            for (int i = 0; i < 16; i++) {
                if(chessLocation[i][1]==-1) continue;
                resetpace();
                move(i);

                for (int j = 0; j < 10; j++) {
                    for (int l = 0; l < 9; l++) {
                        formerpace[j][l]=pace[j][l];
                    }
                }
                for (int j = 0; j < 10; j++) {
                    for (int l = 0; l < 9; l++) {
                        if(formerpace[j][l]){
                            //System.out.print(1+" ");

                            if(ischessed(i,l,j)==-1){




                                //System.out.println(i+" "+j+" "+l);
                                return false;
                            }
                            else {
                                //System.out.println(i+" "+l+" "+j);
                            }



                        }

                    }

                }
                resetpace();
            }
            PrintWriter pt= null;
            try {
                pt = new PrintWriter("src\\主程序\\用户信息.txt");
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }

            for (int i = 0; i < number; i++) {
                if(userdata[i][0].equals(redplayer)){
                    int newscore=Integer.parseInt(userdata[i][2]);
                    newscore++;
                    userdata[i][2]=String.valueOf(newscore);
                }
                pt.print(userdata[i][0]+" ");
                //System.out.println(userdata[i][0]);
                pt.print(userdata[i][1]+" ");
               // System.out.println(userdata[i][1]);
                pt.println(userdata[i][2]);
               // System.out.println("sfdf");


            }
            pt.close();
            this.getContentPane().remove(state);
            JDialog jDialog=new JDialog();



            JLabel jLabel1=new JLabel("游戏结束，红方获胜!!!");
            jLabel1.setBounds(80,20,200,20);
            jDialog.getContentPane().add(jLabel1);



            jDialog.setSize(200,100);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);

            return true;

        }
        else
        {
            for (int i = 16; i < 32; i++) {
                if(chessLocation[i][1]==-1) continue;
                resetpace();
                move(i);

                for (int j = 0; j < 10; j++) {
                    for (int l = 0; l < 9; l++) {
                        formerpace[j][l]=pace[j][l];
                    }
                }
                for (int j = 0; j < 10; j++) {
                    for (int l = 0; l < 9; l++) {
                        if(formerpace[j][l]){
                            //System.out.print(1+" ");

                            if(ischessed(i,l,j)==-1){





                                //System.out.println(i+" "+j+" "+l);
                                return false;
                            }
                            else {

                                //System.out.println(i+" "+l+" "+j);


                            }



                        }

                    }

                }
                resetpace();
            }
            PrintWriter pt= null;
            try {
                pt = new PrintWriter("src\\主程序\\用户信息.txt");
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }

            for (int i = 0; i < number; i++) {
                if(userdata[i][0].equals(blackplayer)){
                    int newscore=Integer.parseInt(userdata[i][2]);
                    newscore++;
                    userdata[i][2]=String.valueOf(newscore);
                }
                pt.print(userdata[i][0]+" ");
                pt.print(userdata[i][1]+" ");
                pt.println(userdata[i][2]);


            }
            pt.close();
            this.getContentPane().remove(state);
            JDialog jDialog=new JDialog();



            JLabel jLabel1=new JLabel("游戏结束，黑方获胜!!!");
            jLabel1.setBounds(80,20,200,20);
            jDialog.getContentPane().add(jLabel1);



            jDialog.setSize(200,100);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);

            return true;

        }







    }
    /*
    public boolean ischessed(){             //用于判断是否将军
        for(int i=0;i<=15;i++){
            if(chessLocation[i][1]==-1) continue;
            move(i);
            if(pace[chessLocation[31][2]][chessLocation[31][1]]==true){
                return true;

            }
            resetpace();


        }
        resetpace();
        for(int i=16;i<=31;i++){
            if(chessLocation[i][1]==-1) continue;
            move(i);
            if(pace[chessLocation[15][2]][chessLocation[15][1]]==true){
                return true;

            }
            resetpace();


        }






        return false;
    }
    */
    public int ischessed(int label,int col,int row){
        //判断走出这一步之后是否会将军  返回0表示走出这一步之后红色会被将军，返回1表示走出这一步之后黑色会被将军 -1表示不会被将军
        //label表示要走的棋子编号，col和row分别表示下一步这个棋子要走到的位置

        int formercol=chessLocation[label][1];
        int formerrow=chessLocation[label][2];
        int label1=isinthisposition(col,row);   //在这一格的棋子 没有就是-1
        int X=0;
        int Y=0;
        int k=0;
        boolean flag=false;
        if(isinthisposition(col,row)!=-1){     //如果这一步发生吃子就先假装吃掉
            flag=true;
             X=chessLocation[label1][1];
             Y=chessLocation[label1][2];
            chessLocation[label1][1]=-1;
            chessLocation[label1][2]=-1;
        }


        chessLocation[label][1]=col;
        chessLocation[label][2]=row;


        for(int i=0;i<=15;i++){
            if(chessLocation[i][1]==-1) continue;
            resetpace();
            move(i);
            if(pace[chessLocation[31][2]][chessLocation[31][1]]==true){
                chessLocation[label][1]=formercol;
                chessLocation[label][2]=formerrow;
                if(flag){
                    chessLocation[label1][1]=X;
                    chessLocation[label1][2]=Y;

                }

                //System.out.println(i);
                k++;
                break;

            }
            resetpace();


        }
        resetpace();
        for(int i=16;i<=31;i++){
            if(chessLocation[i][1]==-1) continue;
            resetpace();
            move(i);
            if(pace[chessLocation[15][2]][chessLocation[15][1]]==true){
                chessLocation[label][1]=formercol;
                chessLocation[label][2]=formerrow;
                if(flag){
                    chessLocation[label1][1]=X;
                    chessLocation[label1][2]=Y;

                }
                //System.out.println(i);

                k=k+2;
                break;

            }
            resetpace();


        }


        chessLocation[label][1]=formercol;
        chessLocation[label][2]=formerrow;
        if(flag){
            chessLocation[label1][1]=X;
            chessLocation[label1][2]=Y;

        }
        resetpace();

        if(k==1){
            return 0;
        } else if (k == 2) {
            return 1;

        }
        else if(k==3){
            return 2;
        }
        else return -1;


    }

    public void readuserdata(){   //读取用户的信息并排序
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

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    //鼠标点击
    public void mouseClicked(MouseEvent e) {
        boolean flag=false;





        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 9; j++) {

                if(e.getSource()==moveButton[i*9+j]){
                    //System.out.println(i+"  "+j);
                    resetpace();
                    loadmovebutton();
                   //System.out.println(chessLocation[k][1]+" "+chessLocation[k][2]);
                    int X=0;
                    int Y=0;
                    boolean flag2=true;
                    boolean flag1=false;
                    int p1=isinthisposition(j,i);
                   // System.out.println(p1);
                    if(isinthisposition(j,i)!=-1){


                        //System.out.println(isinthisposition(j,i));
                        int p=isinthisposition(j,i);
                        //System.out.println(p);
                        X=chessLocation[p][1];
                        Y=chessLocation[p][2];
                        chessLocation[p][1]=-1;
                        chessLocation[p][2]=-1;
                        flag1=true;                                           //用于判断是否发生吃子
                        chessPieces[p1].getButton().setVisible(false);

                    }


                    if(   (ischessed(k,j,i)==0 && k<=15) || (ischessed(k,j,i)==1 && k>15) ){
                        //System.out.println("aaaa");

                        chessPieces[k].getButton().setBounds(143+74*j,107+73*i,65,65);
                        chessLocation[k][1]=j;
                        chessLocation[k][2]=i;
                        step++;
                        this.getContentPane().remove(jLabelstep);
                        this.getContentPane().remove(state);
                        jLabelstep=new JLabel("<html><div style='font-size: 19pt;'>步数"+step);
                        jLabelstep.setBounds(900,100,160,20);
                        if(step%2==0){
                            state=new JLabel("<html><div style='font-size: 19pt;'>状态:红方执子");
                            state.setBounds(900,130,160,20);
                            this.getContentPane().add(state);
                        }
                        else {
                            state=new JLabel("<html><div style='font-size: 19pt;'>状态:黑方执子");
                            state.setBounds(900,130,160,20);
                            this.getContentPane().add(state);
                        }

                        this.getContentPane().add(jLabelstep);
                        //System.out.println("aaa");
                        //System.out.println("bbb");
                        if(isGameOver()){

                            System.out.println("游戏结束");
                            isgameover=true;
                            /*
                            for (int n = 0; n < 32; n++) {
                                resetpace();
                                if(chessLocation[n][1]==-1) continue;
                                move(n);
                                System.out.println(n);
                                for (int l = 0; l < 10; l++) {
                                    for (int m = 0; m < 9; m++) {

                                        if(pace[l][m]){
                                            System.out.print("1 ");
                                        }
                                        else {
                                            System.out.print("0 ");
                                        }
                                    }
                                    System.out.println();
                                }

                                resetpace();
                            }

                             */

                        }
                        else{
                            JDialog jDialog=new JDialog();



                            JLabel jLabel1=new JLabel("将军！！");
                            jLabel1.setBounds(80,20,200,20);
                            jDialog.getContentPane().add(jLabel1);



                            jDialog.setSize(200,100);
                            jDialog.setAlwaysOnTop(true);



                            jDialog.setLocationRelativeTo(null);
                            jDialog.setModal(true);
                            jDialog.setVisible(true);
                        }


                    }

                    else if(ischessed(k,j,i)==-1){
                       // System.out.println(isinthisposition(j,i));
                        //System.out.println(chessLocation[k][1]+" "+chessLocation[k][2]);

                        chessPieces[k].getButton().setBounds(143+74*j,107+73*i,65,65);
                        chessLocation[k][1]=j;
                        chessLocation[k][2]=i;
                        step++;
                        this.getContentPane().remove(jLabelstep);
                        jLabelstep=new JLabel("<html><div style='font-size: 19pt;'>步数:"+step);
                        jLabelstep.setBounds(900,100,100,20);

                        this.getContentPane().add(jLabelstep);
                        this.getContentPane().remove(state);
                        if(step%2==0){
                            state=new JLabel("<html><div style='font-size: 19pt;'>状态:红方执子");
                            state.setBounds(900,130,160,20);
                            this.getContentPane().add(state);
                        }
                        else {
                            state=new JLabel("<html><div style='font-size: 19pt;'>状态:黑方执子");
                            state.setBounds(900,130,160,20);
                            this.getContentPane().add(state);
                        }
                        if(flag1){
                            chessPieces[p1].getButton().setVisible(false);
                        }


                    }
                    else {
                        //chessPieces[k].getButton().setBounds(143+74*j,107+73*i,65,65);
                        JDialog jDialog=new JDialog();
                        if(flag1){
                            chessLocation[p1][1]=X;
                            chessLocation[p1][2]=Y;
                            // System.out.println("nisnf");
                            chessPieces[p1].getButton().setVisible(true);

                        }


                        JLabel jLabel1=new JLabel("不能移动到这，你会被将军！！");
                        jLabel1.setBounds(80,20,200,20);
                        jDialog.getContentPane().add(jLabel1);



                        jDialog.setSize(200,100);
                        jDialog.setAlwaysOnTop(true);



                        jDialog.setLocationRelativeTo(null);
                        jDialog.setModal(true);
                        jDialog.setVisible(true);
                      //  System.out.println(p1);

                       // System.out.println("sdfh");


                    }











                }
            }
        }





        for (int i = 0; i < 32; i++) {
            if(e.getSource()==chessPieces[i].getButton()){
                resetpace();
                loadmovebutton();


                chessPieces[k].getButton().setBorderPainted(false);
                chessPieces[k].getButton().setContentAreaFilled(false);



                k=i;
                flag=true;
                break;


            }

        }
        chessPieces[k].getButton().setBorderPainted(true);
        chessPieces[k].getButton().setContentAreaFilled(true);
        chessPieces[k].getButton().setBackground(Color.RED);;
        resetpace();
        if(flag &&((step%2==0 && k>15)||(step%2==1 && k<=15)) && !isgameover)
        {
            move(k);
            loadmovebutton();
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

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj=e.getSource();
        if(obj==reloginItem){
            System.out.println("重新登录");
            this.setVisible(false);
            new LoginJFrame();


        }
         else if (obj==replayItem) {
            System.out.println("重新游戏");
            this.setVisible(false);
            new GameJFrame(redplayer,blackplayer);


        }
        else if(obj==closeItem){
            System.out.println("关闭游戏");
            System.exit(0);
        }
        else if (obj==accountItem) {
            System.out.println("关于开发者");
            //创建弹框对象
            JDialog jDialog=new JDialog();
            JLabel jLabel=new JLabel(new ImageIcon("中国象棋素材\\棋子和棋盘\\头像.png"));
            JLabel jLabel1=new JLabel("projected by SunJinghan");
            jLabel1.setBounds(80,20,200,20);
            jDialog.getContentPane().add(jLabel1);

            jDialog.setBounds(0,0,195,193);
            jDialog.getContentPane().add(jLabel);

            jDialog.setSize(344,344);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);
        }
        else if (obj == generalrule) {
            JDialog jDialog=new JDialog();
            jDialog.setLayout(null);
            JLabel jLabel=new JLabel(new ImageIcon("中国象棋素材\\规则图片\\总规则.jpg"));
            JLabel jLabel1 = new JLabel("<html><div style='font-size: 19pt;'>中国象棋是一款益智游戏在游戏<br>中玩家需要以吃掉对方的将军为<br>目标，合理的利用自己的棋子。<br>中国象棋的游戏用具由棋盘和棋<br>子组成，对局时，由执红棋的一<br>方先走，双方轮流各走一招，轮<br>到走棋的一方，将某个棋子从一<br>个交叉点走到另一个交叉点，或<br>者吃掉对方的棋子而占领其交叉<br>点，都算走了一步。双方各走一<br>着，称为一个回合。一直进行此<br>过程直至分出胜、负、和对局即<br>终了。</div></html>");
            jLabel1.setBounds(460,0,383,550);
            jLabel.setBounds(50,50,400,409);
            jDialog.getContentPane().add(jLabel1);
            jDialog.getContentPane().add(jLabel);
            jDialog.setSize(800,550);



            jDialog.setAlwaysOnTop(true);




            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);



        } else if (obj == soldierrule) {
            JDialog jDialog=new JDialog();
            jDialog.setLayout(null);
            JLabel jLabel1=new JLabel(new ImageIcon("中国象棋素材\\规则图片\\兵移动规则1.jpg"));
            jLabel1.setBounds(50,20,256,246);

            jDialog.getContentPane().add(jLabel1);

            JLabel jLabel2=new JLabel(new ImageIcon("中国象棋素材\\规则图片\\兵移动规则2.jpg"));
            jLabel2.setBounds(50,290,256,246);

            jDialog.getContentPane().add(jLabel2);

            JLabel jLabel=new JLabel("<html><div style='font-size: 40pt;'>兵在过河之前可以向前移动一格在再过河后可以向前或者向左向右移动一格");
            jLabel.setBounds(400,150,256,300);
            jDialog.getContentPane().add(jLabel);

            //jDialog.setBounds(0,0,195,193);
            jDialog.setSize(800,600);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);
        } else if (obj == cannonrule) {
            JDialog jDialog=new JDialog();
            jDialog.setLayout(null);
            JLabel jLabel=new JLabel(new ImageIcon("中国象棋素材\\规则图片\\炮移动规则.jpg"));
            jLabel.setBounds(50,50,300,481);
            jDialog.getContentPane().add(jLabel);

            JLabel jLabel1=new JLabel("<html><div style='font-size: 40pt;'>炮可以在同一行和同一列不受阻挡的情况下任意移动，并可以攻击同一行列一个棋子后的棋子，俗称“隔山打牛”");
            jLabel1.setBounds(400,20,256,500);
            jDialog.getContentPane().add(jLabel1);

            //jDialog.setBounds(0,0,195,193);
            jDialog.setSize(800,600);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);
        }
        else if(obj==carrule){
            JDialog jDialog=new JDialog();
            jDialog.setLayout(null);
            JLabel jLabel=new JLabel(new ImageIcon("中国象棋素材\\规则图片\\车移动规则.jpg"));
            jLabel.setBounds(50,250,550,340);
            jDialog.getContentPane().add(jLabel);

            JLabel jLabel1=new JLabel("<html><div style='font-size: 40pt;'>车可以在同一行和同一列不受阻挡的情况下任意移动，并可以吃掉同一行列的敌方棋子");
            jLabel1.setBounds(50,20,600,180);
            jDialog.getContentPane().add(jLabel1);

            //jDialog.setBounds(0,0,195,193);
            jDialog.setSize(800,650);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);

        } else if (obj==houserule) {
            JDialog jDialog=new JDialog();
            jDialog.setLayout(null);
            JLabel jLabel=new JLabel(new ImageIcon("中国象棋素材\\规则图片\\马移动规则.jpg"));
            jLabel.setBounds(50,50,400,380);
            jDialog.getContentPane().add(jLabel);

            JLabel jLabel1=new JLabel("<html><div style='font-size: 28pt;'>马可以走日字，并吃掉在自己行走范围内的敌方棋子，但是档马行走时，第一步直行或横行处有别的棋子（无论己方或是对方棋子）挡住，则不许走过去，俗称：蹩马腿。");
            jLabel1.setBounds(470,50,256,400);
            jDialog.getContentPane().add(jLabel1);

            //jDialog.setBounds(0,0,195,193);
            jDialog.setSize(800,550);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);

        }
        else if (obj==elephantrule) {
            JDialog jDialog=new JDialog();
            jDialog.setLayout(null);
            JLabel jLabel=new JLabel(new ImageIcon("中国象棋素材\\规则图片\\象移动规则.jpg"));
            jLabel.setBounds(50,50,536,500);
            jDialog.getContentPane().add(jLabel);

            JLabel jLabel1=new JLabel("<html><div style='font-size: 28pt;'>象可以在河界的一侧移动，每一步只可以沿对角线方向移动两点，可使用汉字中的田字形象地表述：田字格的对角线，俗称相（象）走田字。当相（象）行走路线中，即田字中心有棋子时（无论己方或是对方棋子），则不允许走过去，俗称：塞相（象）眼。");
            jLabel1.setBounds(600,30,256,570);
            jDialog.getContentPane().add(jLabel1);


            //jDialog.setBounds(0,0,195,193);
            jDialog.setSize(900,700);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);

        }
        else if (obj==guardrule) {
            JDialog jDialog=new JDialog();
            jDialog.setLayout(null);
            JLabel jLabel=new JLabel(new ImageIcon("中国象棋素材\\规则图片\\士移动规则.jpg"));
            jLabel.setBounds(50,50,400,386);
            jDialog.getContentPane().add(jLabel);

            JLabel jLabel1=new JLabel("<html><div style='font-size: 40pt;'>士只能在九宫内移动,每一步只可以沿对角线方向移动一点");
            jLabel1.setBounds(470,30,256,300);
            jDialog.getContentPane().add(jLabel1);


            //jDialog.setBounds(0,0,195,193);
            jDialog.setSize(800,550);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);

        }
        else if (obj==kingrule) {
            JDialog jDialog=new JDialog();
            jDialog.setLayout(null);
            JLabel jLabel=new JLabel(new ImageIcon("中国象棋素材\\规则图片\\将移动规则.jpg"));
            jLabel.setBounds(50,50,400,370);
            jDialog.getContentPane().add(jLabel);

            JLabel jLabel1=new JLabel("<html><div style='font-size: 28pt;'>将只能在九宫内移动移动规则：每一步只可以水平或垂直移动一点特殊规则：帅和将不准在同一直线上直接对面（中间无棋子），如一方已先占据位置，则另一方必须回避，否则就算输");
            jLabel1.setBounds(470,20,256,460);
            jDialog.getContentPane().add(jLabel1);

            //jDialog.setBounds(0,0,195,193);
            jDialog.setSize(800,550);
            jDialog.setAlwaysOnTop(true);



            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);

        }
    }
}
