package com.nuist.spring.vo;

import lombok.Data;

@Data
public class ResultVo<T> {
    private Integer code;
    private String message;
    private T data;

    public static <T> ResultVo<T> success(){
        return success(null);
    }
    public static <T> ResultVo<T> success(T data){
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setCode(200);
        resultVo.setMessage("success");
        resultVo.setData(data);
        return resultVo;
    }

    public static <T> ResultVo<T> success(T data,String  message){
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setCode(200);
        resultVo.setMessage(message);
        resultVo.setData(data);
        return resultVo;
    }

    public static <T> ResultVo<T> error(Integer code, String message){
        ResultVo<T> resultVo = new ResultVo<>();
        resultVo.setCode(code);
        resultVo.setMessage(message);
        return resultVo;
    }

    public static <T> ResultVo<T> error(String message){
        return error(500,message);
    }
}
