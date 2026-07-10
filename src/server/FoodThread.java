package server;

import controller.FoodController;
import utils.Request;
import utils.Response;

import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.sql.SQLOutput;

public class FoodThread extends Thread{
    FoodController controller = new FoodController();

    Socket skt;
    public FoodThread(Socket skt){
        this.skt=skt;
    }
    @Override
    public void run(){
        try{
            //接收菜单
            InputStream is = skt.getInputStream();
            //接收定义的请求对象
            ObjectInputStream ois = new ObjectInputStream(is);
            Request request = (Request) ois.readObject();
            System.out.println("服务员已完成客户点菜~");
            //转交给厨师长
            //TODO:厨师长
            Response response = controller.work(request);
            //呈给客户
            OutputStream os = skt.getOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(os);
            oos.writeObject(response);
            oos.close();
            os.close();
            skt.close();

        }catch (Exception e){
            e.printStackTrace();
        }

    }

}
