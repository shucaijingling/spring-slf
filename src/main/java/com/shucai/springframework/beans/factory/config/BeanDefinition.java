package com.shucai.springframework.beans.factory.config;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class BeanDefinition {
    
    private Class beanClass;
    
    public BeanDefinition(Class beanClass) {
        this.beanClass = beanClass;
    }
    
    public Class getBeanClass() {
        return beanClass;
    }
    
    public void setBeanClass(Class beanClass) {
        this.beanClass = beanClass;
    }
}
