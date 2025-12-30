package com.shucai.springframework.beans.factory.config;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.ConfigurableListableBeanFactory;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface BeanFactoryPostProcessor {
    
    void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException;
}
