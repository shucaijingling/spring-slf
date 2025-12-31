package com.shucai.springframework.test.bean;

import com.shucai.springframework.beans.factory.FactoryBean;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class ProxyBeanFactory implements FactoryBean<IUserDao> {
    @Override
    public IUserDao getObject() throws Exception {
        InvocationHandler handler = (proxy, method, args) -> {
            
            if ("toString".equals(method.getName())) return this.toString();
            Map<String, String> hashMap = new HashMap<>();
            hashMap.put("10001", "蔬菜精灵1");
            hashMap.put("10002", "蔬菜精灵2");
            hashMap.put("10003", "蔬菜精灵3");
            return "你被代理了 " + method.getName() + "：" + hashMap.get(args[0].toString());
        };
        return (IUserDao) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{IUserDao.class}, handler);
    }
    
    @Override
    public Class<?> getObjectType() {
        return IUserDao.class;
    }
    
    @Override
    public boolean isSingleton() {
        return true;
    }
}
