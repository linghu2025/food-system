package utils;

import java.io.Serializable;

//设计一个统一给前台的返回类型 当中描述处理结果
public class Response implements Serializable {
    private int result = -1;

    public void setResult(int result) {
        this.result = result;
    }
    public int getResult() {
        return result;
    }
}
