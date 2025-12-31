package com.shucai.springframework.beans.factory.config;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface SingletonBeanRegistry {
    
    Object getSingleton(String beanName);
    
    void destroySingleton();
}
