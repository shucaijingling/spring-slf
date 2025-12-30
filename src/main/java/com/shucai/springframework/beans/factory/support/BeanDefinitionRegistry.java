package com.shucai.springframework.beans.factory.support;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.config.BeanDefinition;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface BeanDefinitionRegistry {
    
    void registerBeanDefinition(String beanName, BeanDefinition beanDefinition);
    
    BeanDefinition getBeanDefinition(String beanName) throws BeansException;
    
    boolean containsBeanDefinition(String beanName);
    
    String[] getBeanDefinitionNames();
}
