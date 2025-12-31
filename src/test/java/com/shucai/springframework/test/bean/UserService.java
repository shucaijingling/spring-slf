package com.shucai.springframework.test.bean;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.ApplicationContextAware;
import com.shucai.springframework.beans.factory.BeanClassLoaderAware;
import com.shucai.springframework.beans.factory.BeanFactory;
import com.shucai.springframework.beans.factory.BeanFactoryAware;
import com.shucai.springframework.beans.factory.BeanNameAware;
import com.shucai.springframework.context.ApplicationContext;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class UserService implements BeanNameAware, BeanClassLoaderAware, ApplicationContextAware, BeanFactoryAware {
    
    private ApplicationContext applicationContext;
    private BeanFactory beanFactory;
    
    private String uId;
    private String company;
    private String location;
    private UserDao userDao;
    
    public String queryUserInfo() {
        return userDao.queryUserName(uId) + "," + company + "," + location;
    }
    
    public String getuId() {
        return uId;
    }
    
    public void setuId(String uId) {
        this.uId = uId;
    }
    
    public String getCompany() {
        return company;
    }
    
    public void setCompany(String company) {
        this.company = company;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public UserDao getUserDao() {
        return userDao;
    }
    
    public void setUserDao(UserDao userDao) {
        this.userDao = userDao;
    }
    
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }
    
    @Override
    public void setbeanClassLoader(ClassLoader classLoader) {
        System.out.println("ClassLoader：" + classLoader);
    }
    
    @Override
    public void setBeanFactory(BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
    }
    
    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name is：" + name);
    }
    
    public ApplicationContext getApplicationContext() {
        return applicationContext;
    }
    
    public BeanFactory getBeanFactory() {
        return beanFactory;
    }
}
