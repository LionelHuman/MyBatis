package com.mybatis.bank.utils;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

/**
 * MyBatis工具类
 *
 * @author Lionel Human
 */
public class SqlSessionUtil {
    private static final SqlSessionFactory sqlSessionFactory;

    /**
     * 类加载时初始化sqlSessionFactory对象
     */
    static {
        try {
            SqlSessionFactoryBuilder sqlSessionFactoryBuilder = new SqlSessionFactoryBuilder();
            sqlSessionFactory = sqlSessionFactoryBuilder.build(Resources.getResourceAsStream("mybatis-config.xml"));
        } catch (Exception e) {
            // 不要吞掉异常，配置/XML 出错时应该立刻暴露
            throw new ExceptionInInitializerError(e);
        }
    }

    private static final ThreadLocal<SqlSession> local = new ThreadLocal<>();

    /**
     * 获取当前线程的会话：同一线程内多次调用返回同一个 SqlSession（非自动提交）。
     * 由调用方负责 commit/rollback，并在最后调用 {@link #close(SqlSession)}。
     *
     * @return 当前线程的会话对象
     */
    public static SqlSession openSession() {
        SqlSession sqlSession = local.get();
        if (sqlSession == null) {
            sqlSession = sqlSessionFactory.openSession();
            local.set(sqlSession);
        }
        return sqlSession;
    }

    /**
     * 关闭当前线程的 SqlSession 并从 ThreadLocal 中移除。
     *
     * @param sqlSession 要关闭的会话
     */
    public static void close(SqlSession sqlSession) {
        try {
            if (sqlSession != null) {
                sqlSession.close();
            }
        } finally {
            local.remove();
        }
    }
}
