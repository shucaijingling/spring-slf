package com.shucai.springframework.beans.factory;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface BeanFactoryAware extends Aware {
    
    void setBeanFactory(BeanFactory beanFactory);
}
