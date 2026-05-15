package 主程序;

import javax.swing.*;

public   class ChessPieces {
    JButton button;
    int LocationX;
    int LocationY;
    String imagePath;

    public ChessPieces(int x, int y, String imagePath) {
        this.LocationX = x;
        this.LocationY = y;
        this.button = new JButton();
        this.button.setBounds(x, y, 65, 65); // 设置按钮的位置和大小
        //this.button.addMouseListener(this);


        // 设置按钮的图片
        this.button.setIcon(new ImageIcon(imagePath));
        this.button.setBorderPainted(false);
        this.button.setContentAreaFilled(false);

    }



    public void setButton(String s) {
        this.button = new JButton(new ImageIcon(s));
    }

    public JButton getButton() {
        return this.button;
    }







}
