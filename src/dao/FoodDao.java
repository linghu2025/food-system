package dao;

import utils.CF;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FoodDao {

    //通过用户名获取用户id
    public int selectUidByUserName(String username){
        String sql = "select id from f_user where username = ?";
        try(
                Connection conn = CF.getConn();
                PreparedStatement pst = conn.prepareStatement(sql)
        ){
                pst.setString(1, username);
                ResultSet rs = pst.executeQuery();
                if(!rs.next())
                        return 0;
                int id = rs.getInt("id");
                return id;
        }catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }
    //通过菜品名 获取id
    public int selectFidByName(String name){
        String sql = "select id from food where name = ?";
        try(
                Connection conn = CF.getConn();
                PreparedStatement pst = conn.prepareStatement(sql)
        ){
            pst.setString(1, name);
            ResultSet rs = pst.executeQuery();
            if(!rs.next())
                return 0;
            int id = rs.getInt("id");
            return id;
        }catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    //添加订单
    public boolean  addOrder(String id,int uid){
         String sql = "insert into dd value(?,now(),?) ";
        try(
            Connection conn = CF.getConn();
            PreparedStatement pst = conn.prepareStatement(sql)
        ){
            pst.setString(1, id);
            pst.setInt(2, uid);
            int i = pst.executeUpdate();
            return  i>0;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    //添加订单项
    public boolean  addOrderItem(String oid,int fid){
        String sql = "insert into ddf value(null,?,?) ";
        try(
            Connection conn = CF.getConn();
            PreparedStatement pst = conn.prepareStatement(sql)
        ){
            pst.setString(1, oid);
            pst.setInt(2, fid);
            int i = pst.executeUpdate();
            return  i>0;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
