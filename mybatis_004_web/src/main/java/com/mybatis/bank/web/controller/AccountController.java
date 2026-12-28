package com.mybatis.bank.web.controller;

import com.mybatis.bank.exception.AppException;
import com.mybatis.bank.exception.MoneyNotEnoughException;
import com.mybatis.bank.service.AccountService;
import com.mybatis.bank.service.impl.AccountServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * 账户控制器
 * @author Lionel Human
 */
@WebServlet("/transfer")
public class AccountController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 获取响应流
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // 获取账户信息
        String fromActno = request.getParameter("fromActno");
        String toActno = request.getParameter("toActno");
        String moneyStr = request.getParameter("money");

        // 基本参数校验
        if (isBlank(fromActno) || isBlank(toActno) || isBlank(moneyStr)) {
            out.print("请填写完整的转出账户、转入账户和转账金额。");
            return;
        }

        double money;
        try {
            money = Double.parseDouble(moneyStr.trim());
        } catch (NumberFormatException e) {
            out.print("转账金额格式不正确。");
            return;
        }
        if (money <= 0) {
            out.print("转账金额必须大于 0。");
            return;
        }

        // 调用业务方法完成转账
        try {
            // 注意：创建service对象的代码必须放到 doPost 方法内部，以局部变量的方式创建。
            // 如果定义为实例变量，会导致service对象单例，service对象单例就会导致dao单例。
            // 将来dao对象是通过mybatis接口代理机制生成的，而接口代理生成的对象必须要保证一个线程一个。如果dao是单例的就会有问题。
            AccountService accountService = new AccountServiceImpl();

            accountService.transfer(fromActno, toActno, money);
            out.print("<h1>转账成功！！！</h1>");
        } catch (MoneyNotEnoughException e) {
            out.print(e.getMessage());
        } catch (AppException e) {
            out.print(e.getMessage());
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
