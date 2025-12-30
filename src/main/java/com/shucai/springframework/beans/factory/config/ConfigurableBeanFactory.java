package com.shucai.springframework.beans.factory.config;

import com.shucai.springframework.beans.factory.HierarchicalBeanFactory;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface ConfigurableBeanFactory extends HierarchicalBeanFactory, SingletonBeanRegistry {
    
    String SCOPE_SINGLETON = "singleton";
    String SCOPE_PROTOTYPE = "protype";
    
    void addBeanPostProcessor(BeanPostProcessor beanPostProcessor);
}
