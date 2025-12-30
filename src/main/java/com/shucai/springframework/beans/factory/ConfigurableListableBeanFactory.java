package com.shucai.springframework.beans.factory;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.config.AutowireCapableBeanFactory;
import com.shucai.springframework.beans.factory.config.BeanDefinition;
import com.shucai.springframework.beans.factory.config.ConfigurableBeanFactory;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface ConfigurableListableBeanFactory extends ListableBeanFactory, AutowireCapableBeanFactory, ConfigurableBeanFactory {
    
    BeanDefinition getBeanDefinition(String beanName) throws BeansException;
    
    
    void preInstantiationSingletons() throws BeansException;
}
