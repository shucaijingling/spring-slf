package com.shucai.springframework.beans.factory;

import com.shucai.springframework.beans.BeansException;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface BeanFactory {
    
    Object getBean(String name) throws BeansException;
    
    Object getBean(String name, Object... args) throws BeansException;
    
    <T> T getBean(String name, Class<T> requiredType) throws BeansException;
}