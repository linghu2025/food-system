package client;

import utils.Ajax;
import utils.Request;
import utils.Response;

import javax.swing.*;
import java.awt.*;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class OrderFrame {
    JFrame frame;
    JPanel center,east,south,cc,cs;
    JLabel pic,title,total;
    JButton enter,submit,reset;
    List list; //图形界面中的List 不是集合
    //定义一个map 存储菜品的信息
    Map<String,Integer> map=new HashMap<String,Integer>();
    String current = "红烧肉";
    static String username;
    int sum;
    public OrderFrame() throws Exception {
        frame = new JFrame("点餐界面");
        createMenu();
        center = new JPanel(new BorderLayout());
        east = new JPanel(new BorderLayout());
        south = new JPanel(new FlowLayout());
        cc = new JPanel(new BorderLayout());
        cs = new JPanel(new FlowLayout());

        pic = new JLabel(new ImageIcon("img/红烧肉.jpg"));
        title = new JLabel("红烧肉：180元");
        total = new JLabel("当前总共消费：0 元");

        enter = new JButton("我要点这道菜");
        enter.addActionListener(ac->{
                list.add(current);
                //获取当前的菜品价格
               int price = map.get(current);
               //计算总价格
               sum+= price;
               total.setText("当前总消费："+sum+" 元");
        });
        submit = new JButton("提交菜单");
        submit.addActionListener(ac->{
            String[] foods = list.getItems();
            if(foods.length==0){
                JOptionPane.showMessageDialog(frame,"你还未点任何菜品!");
                return;
            }
            String str  = "";
            for(String food:foods){
                str+=food+",";
            }
            Request request = new Request();
            request.setAskNo(1003);
            request.setParameter("username",username);
            request.setParameter("foods",str);
            Response response = Ajax.sendRequest(request);
            if(response.getResult()==1){
                JOptionPane.showMessageDialog(frame,"下单成功");
                list.removeAll();
                total.setText("当前总消费：0 元");
                sum = 0;
            }else{
                JOptionPane.showMessageDialog(frame,"下单失败");
            }
        });
        reset = new JButton("重置菜单");
        reset.addActionListener(ac->{
            list.removeAll();
            total.setText("当前总消费：0 元");
            sum = 0;
        });
        list = new List();
        list.setFont(new Font("宋体",1,18));
        list.add("餐巾纸");

        cc.add(pic);
        cs.add(title);

        center.add(cc,BorderLayout.CENTER);
        center.add(cs,BorderLayout.SOUTH);

        east.add(list);

        south.add(enter);
        south.add(submit);
        south.add(reset);
        south.add(total);

        frame.add(south,BorderLayout.SOUTH);
        frame.add(center,BorderLayout.CENTER);
        frame.add(east,BorderLayout.EAST);

        frame.setSize(800,600);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(3);
    }

    public static void main(String[] args)throws Exception {
        new OrderFrame();
    }
    public void createMenu() throws Exception {
        JMenuBar menuBar = new JMenuBar();

        Properties menuPro = new Properties();
        menuPro.load(new FileReader("cfg/config.properties"));
        Set<String> menuNames = menuPro.stringPropertyNames();
        for(String menuName:menuNames){
            JMenu menu = new JMenu(menuName);
            String fileName = menuPro.getProperty(menuName);
            Properties itemPro = new Properties();
            itemPro.load(new FileReader("cfg/"+fileName));
            Set<String> itemNames = itemPro.stringPropertyNames();
            for(String itemName:itemNames){
                JMenuItem item = new JMenuItem(itemName);
                item.addActionListener(ac->{
                    //获取正在选择菜品名
                    String cmd = ac.getActionCommand();
                    //更换菜品图片
                    pic.setIcon(new ImageIcon("img/"+cmd+".jpg"));
                    //改变标签上的价格
                    Integer p = map.get(cmd);
                    title.setText(cmd +"："+p+" 元");
                    current = cmd;
                });
                menu.add(item);
                map.put(itemName,Integer.parseInt(itemPro.getProperty(itemName)));
            }
            menuBar.add(menu);
        }
        frame.setJMenuBar(menuBar);
    }


}
