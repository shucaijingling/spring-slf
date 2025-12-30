package com.shucai.springframework.beans.factory.config;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class BeanReference {
    
    private final String beanName;
    
    public BeanReference(String beanName) {
        this.beanName = beanName;
    }
    
    public String getBeanName() {
        return beanName;
    }
}
