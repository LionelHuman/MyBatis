package com.mybatis.bank.service.impl;

import org.apache.ibatis.session.SqlSession;

import com.mybatis.bank.dao.AccountDao;
import com.mybatis.bank.dao.impl.AccountDaoImpl;
import com.mybatis.bank.exception.AppException;
import com.mybatis.bank.exception.MoneyNotEnoughException;
import com.mybatis.bank.pojo.Account;
import com.mybatis.bank.service.AccountService;
import com.mybatis.bank.utils.SqlSessionUtil;

public class AccountServiceImpl implements AccountService {

    private AccountDao accountDao = new AccountDaoImpl();

    @Override
    public void transfer(String fromActno, String toActno, double money)
            throws MoneyNotEnoughException, AppException {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        try {
            Account fromAct = accountDao.selectByActno(fromActno);
            if (fromAct == null) {
                throw new AppException("转出账户不存在：" + fromActno);
            }
            if (fromAct.getBalance() < money) {
                throw new MoneyNotEnoughException("对不起，您的余额不足。");
            }

            Account toAct = accountDao.selectByActno(toActno);
            if (toAct == null) {
                throw new AppException("转入账户不存在：" + toActno);
            }

            fromAct.setBalance(fromAct.getBalance() - money);
            toAct.setBalance(toAct.getBalance() + money);

            accountDao.update(fromAct);
            accountDao.update(toAct);
            sqlSession.commit();
        } catch (MoneyNotEnoughException | AppException e) {
            sqlSession.rollback();
            throw e;
        } catch (Exception e) {
            sqlSession.rollback();
            throw new AppException("转账失败，未知原因！");
        } finally {
            SqlSessionUtil.close(sqlSession); // 无论成功失败都关闭并 remove ThreadLocal
        }
    }
}