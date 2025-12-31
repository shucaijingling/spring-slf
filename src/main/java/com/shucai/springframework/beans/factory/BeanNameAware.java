package com.shucai.springframework.beans.factory;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface BeanNameAware extends Aware {
    
    void setBeanName(String name);
}
