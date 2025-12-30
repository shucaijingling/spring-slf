package com.shucai.springframework.beans.factory.config;

import com.shucai.springframework.beans.BeansException;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface BeanPostProcessor {
    Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException;
    
    
    Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException;
}
