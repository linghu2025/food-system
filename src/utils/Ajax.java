package utils;

import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Ajax {
    //封装客户端发送请求得 工具类
    public static Response sendRequest(Request request){
        try{
            Socket socket = new Socket("127.0.0.1",9527);
            OutputStream out = socket.getOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(out);
            oos.writeObject(request);
            InputStream is = socket.getInputStream();
            ObjectInputStream ois = new ObjectInputStream(is);
            Response response = (Response) ois.readObject();
            oos.close();
            ois.close();
            socket.close();
            return response;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        Request request = new Request();
        request.setAskNo(1001);
        request.setParameter("username","zs");
        request.setParameter("password","123123");
        Response response = sendRequest(request);
        System.out.println(response.getResult());

    }

}
