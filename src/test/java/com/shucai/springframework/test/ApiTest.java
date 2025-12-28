package com.shucai.springframework.test;

import com.shucai.springframework.BeanDefinition;
import com.shucai.springframework.BeanFactory;
import com.shucai.springframework.test.bean.UserService;
import org.junit.Test;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class ApiTest {
    
    @Test
    public void test_BeanFactory() {
        BeanFactory beanFactory = new BeanFactory();
        
        BeanDefinition beanDefinition = new BeanDefinition(new UserService());
        beanFactory.registerBeanDefinition("userService", beanDefinition);
        
        UserService userService = (UserService) beanFactory.getBean("userService");
        userService.queryUserInfo();
        
    }
}
