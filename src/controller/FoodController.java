package controller;

import service.FoodService;
import utils.Request;
import utils.Response;

public class FoodController {
    FoodService foodService = new FoodService();

    public Response work(Request request) {
        switch (request.getAskNo()){
            case 1001:
                return this.register(request);
            case 1002:
                return this.login(request);
            case 1003:
                return this.addOrder(request);
            default:
                return null;
        }
    }
    //注册方法
    private Response register(Request request) {
        System.out.println("注册的方法执行了");
        //获取参数信息
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        //TODO: 交给厨师 做菜
        int result = foodService.register(username, password);
        Response response = new Response();
        response.setResult(result);
        return response;
    }
    //登录方法
    private Response login(Request request) {
        System.out.println("登录的方法执行了");
        //获取参数信息
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        //TODO: 交给厨师 做菜
        int result = foodService.login(username, password);
        Response response = new Response();
        response.setResult(result);
        return response;
    }
    //下单方法
    private Response addOrder(Request request) {
        String username = request.getParameter("username");
        String str = request.getParameter("foods");
        //爆炒腰花,鱼香肉丝
        //["爆炒腰花","鱼香肉丝"]
        String[] foods = str.split(",");
        int result = foodService.addOrder(username,foods);
        Response response = new Response();
        response.setResult(result);
        return response;
    }
}
