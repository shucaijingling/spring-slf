package com.shucai.springframework;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class BeanDefinition {
    
    private Object bean;
    
    public BeanDefinition(Object bean) {
        this.bean = bean;
    }
    
    public Object getBean() {
        return bean;
    }
}
