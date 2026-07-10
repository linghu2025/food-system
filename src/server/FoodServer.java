package server;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//??????? ??????????????
public class FoodServer {
    public static void main(String[] args) throws Exception {
        ExecutorService es = Executors.newFixedThreadPool(5);
        ServerSocket server = new ServerSocket(9527);
        boolean flag = true;
        while(flag){
            //??????? ?????????????????
            Socket socket = server.accept();
            //TODO: ??????????????
            FoodThread th = new FoodThread(socket);
            es.submit(th);
        }
        server.close();
        es.shutdown();
    }
}
