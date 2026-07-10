package service;

import dao.FoodDao;
import dao.UserDao;

import java.util.UUID;

public class FoodService {
    //引入配菜师
    UserDao userDao = new UserDao();
    FoodDao foodDao = new FoodDao();

    public int login(String username,String password){
        //TODO: 使用配菜师 配的蔬菜 进行加工
        if(!userDao.exists(username))
            return 1; //用户不存在
        if(userDao.checkUser(username,password))
            return 2; //登录成功
        return  0; //密码错误
    }

    public int register(String username,String password){
        if(userDao.exists(username))
            return 1; //用户名已存在
        if(userDao.addUser(username,password))
            return 2;  //注册成功
        return  0; //注册失败
    }

    public int addOrder(String username,String[] foods){
        int uid = foodDao.selectUidByUserName(username);
        //123gh1283g8173g8127
        String oid = UUID.randomUUID().toString().replaceAll("-","");
        //生成订单
        boolean flag = foodDao.addOrder(oid,uid);
        if(flag){
            for (String name:foods){
                int fid = foodDao.selectFidByName(name);
                foodDao.addOrderItem(oid,fid);
            }
        }
        return flag?1:0;
    }
}
