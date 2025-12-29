package com.shucai.springframework.test;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.config.BeanDefinition;
import com.shucai.springframework.beans.factory.support.DefaultListableBeanFactory;
import com.shucai.springframework.test.bean.UserService;
import org.junit.Test;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class ApiTest {
    
    @Test
    public void test_BeanFactory() throws BeansException {
        DefaultListableBeanFactory beanfactory = new DefaultListableBeanFactory();
        
        BeanDefinition beanDefinition = new BeanDefinition(UserService.class);
        beanfactory.registerBeanDefinition("userService", beanDefinition);
        
        UserService userService = (UserService) beanfactory.getBean("userService");
        userService.queryUserInfo();
        
        UserService userService_singleton = (UserService) beanfactory.getBean("userService");
        userService_singleton.queryUserInfo();
        
    }
    
    @Test
    public void test_BeanFactory_3_cglib() throws BeansException {
        DefaultListableBeanFactory beanfactory = new DefaultListableBeanFactory();
        
        BeanDefinition beanDefinition = new BeanDefinition(UserService.class);
        beanfactory.registerBeanDefinition("userService", beanDefinition);
        
        UserService userService_singleton = (UserService) beanfactory.getBean("userService", "蔬菜精灵");
        userService_singleton.queryUserInfo();
        
    }
}
