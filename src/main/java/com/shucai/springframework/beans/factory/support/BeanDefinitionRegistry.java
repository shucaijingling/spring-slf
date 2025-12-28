package com.shucai.springframework.beans.factory.support;

import com.shucai.springframework.beans.factory.config.BeanDefinition;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface BeanDefinitionRegistry {
    
    void registerBeanDefinition(String beanName, BeanDefinition beanDefinition);
}
