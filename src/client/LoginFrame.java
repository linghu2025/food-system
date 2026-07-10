package client;

import utils.Ajax;
import utils.Request;
import utils.Response;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class LoginFrame {
    JFrame frame;
    JPanel top,center,bottom;
    JLabel lab1,lab2,pic;
    JTextField username;
    JPasswordField password; //密码输入框 加密
    JButton register,submit,reset;
    JButton[] bts;
    public LoginFrame(){
        frame = new JFrame("盛世大酒店点餐系统 v0.8");
        top = new JPanel(new FlowLayout());
        center = new JPanel(new BorderLayout());
        bottom = new JPanel(new GridLayout(4,9));
        lab1 = new JLabel("用户名");
        lab2 = new JLabel("密码：");
        pic = new JLabel(new ImageIcon("img/enter.jpg"));
        username = new JTextField(12);
        password = new JPasswordField(12);
        //设置为不可用 让用户使用后软键盘输入密码
        password.setEnabled(false);
        register = new JButton("注册");
        register.addActionListener(ac->{
            String name = username.getText();
            String pwd = password.getText();
            if("".equals(name)){
                JOptionPane.showMessageDialog(frame,"用户名不能为空");
                return;
            }
            if("".equals(pwd)){
                JOptionPane.showMessageDialog(frame,"密码不能为空");
                return;
            }
            Request  request = new Request();
            request.setAskNo(1001);
            request.setParameter("username",name);
            request.setParameter("password",pwd);
            Response response = Ajax.sendRequest(request);
            if(response.getResult()==1){
                JOptionPane.showMessageDialog(frame,"用户名已存在");
            }else if(response.getResult()==2){
                JOptionPane.showMessageDialog(frame,"注册成功");
            }else{
                JOptionPane.showMessageDialog(frame,"注册错误");
            }
        });
        submit = new JButton("登录");
        submit.addActionListener(ac->{
            String name = username.getText();
            String pwd = password.getText();
            if("".equals(name)){
                JOptionPane.showMessageDialog(frame,"用户名不能为空");
                return;
            }
            if("".equals(pwd)){
                JOptionPane.showMessageDialog(frame,"密码不能为空");
                return;
            }
            Request  request = new Request();
            request.setAskNo(1002);
            request.setParameter("username",name);
            request.setParameter("password",pwd);
            Response response = Ajax.sendRequest(request);
            if(response.getResult()==1){
                JOptionPane.showMessageDialog(frame,"用户名不存在");
            }else if(response.getResult()==2){
                JOptionPane.showMessageDialog(frame,"登录成功");
                //切换到 下单界面
                frame.setVisible(false);
                OrderFrame.username = name;
                try {
                    new OrderFrame();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }else{
                JOptionPane.showMessageDialog(frame,"密码错误");
            }
        });
        reset = new JButton("重置");
        addAll(top,lab1,username,lab2,password,register,submit,reset);
        //设置中间的背景如图
        center.add(pic);
        //底部软键盘
        bts = new JButton[36];
        for(int i=0;i<bts.length;i++){
            bts[i] = new JButton(i<10? i +"" :(char)(i+87)+ "" );
            //设置按钮背景色
            bts[i].setBackground(new Color(
                    226+ new Random().nextInt(30),
                    226+ new Random().nextInt(30),
                    226+ new Random().nextInt(30)
            ));
            bts[i].addActionListener(ac->{
                //获取正在点击的按钮文本
                String val = ac.getActionCommand();
                //获取密码的旧值
                String old = password.getText();
                password.setText(old + val);
            });
            bottom.add(bts[i]);
        }

        frame.add(top,BorderLayout.NORTH);
        frame.add(center,BorderLayout.CENTER);
        frame.add(bottom,BorderLayout.SOUTH);
        frame.setSize(800,600);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(3);
    }

    public static void main(String[] args) {
        new LoginFrame();
    }

    public static void addAll(Container ctn,Component ... cs){
        for(Component c: cs){
            ctn.add(c);
        }
    }



}
