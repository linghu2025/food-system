package dao;

import utils.CF;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDao {

    //验证用户名密码 是否正确
    public boolean checkUser(String username,String password){
        String sql = "select * from f_user where username =? and password = ?";
        try(
                Connection con = CF.getConn();
                PreparedStatement pst = con.prepareStatement(sql);
        ){
                pst.setString(1,username);
                pst.setString(2,password);
                //获取结果集
                ResultSet resultSet = pst.executeQuery();
                return  resultSet.next();
        }catch (Exception e){
            e.printStackTrace();
            return  false;
        }
    }

    //验证用户名不重复
    public boolean exists(String username){
        String sql = "select * from f_user where username =? ";
        try(
                Connection con = CF.getConn();
                PreparedStatement pst = con.prepareStatement(sql);
        ){
            pst.setString(1,username);
            //获取结果集
            ResultSet resultSet = pst.executeQuery();
            return  resultSet.next();
        }catch (Exception e){
            e.printStackTrace();
            return  false;
        }
    }

    public boolean addUser(String username,String password){
        String sql = "insert into f_user(username,password) values(?,?) ";
        try(
                Connection con = CF.getConn();
                PreparedStatement pst = con.prepareStatement(sql);
        ){
            pst.setString(1,username);
            pst.setString(2,password);
            //获取操作成功的条数
            int i = pst.executeUpdate();
            return i > 0;
        }catch (Exception e){
            e.printStackTrace();
            return  false;
        }
    }

}
