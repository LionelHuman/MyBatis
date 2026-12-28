package com.mybatis.bank.exception;

/**
 * 应用异常
 * @author Lionel Human
 */
public class AppException extends Exception{
    public AppException(){}
    public AppException(String msg){ super(msg); }
}
