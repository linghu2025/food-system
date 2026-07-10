package utils;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

//当前描述来意  以及携带数据
public class Request implements Serializable {//实现序列化
    // 连接来意 1001=注册 1002=登录 1003=点餐
    private int askNo = -1;

    public void setAskNo(int askNo) {
        this.askNo = askNo;
    }
    public int getAskNo() {
        return askNo;
    }
    //参数
    Map<String,String> params = new HashMap<>();
    public void setParameter(String k,String v){
        params.put(k,v);
    }
    public String getParameter(String k){
        return params.get(k);
    }

}
