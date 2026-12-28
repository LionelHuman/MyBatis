package com.mybatis.bank.exception;

/**
 * 余额不足异常
 * @author Lionel Human
 */
public class MoneyNotEnoughException extends Exception{
    public MoneyNotEnoughException(){}
    public MoneyNotEnoughException(String msg){ super(msg); }
}
