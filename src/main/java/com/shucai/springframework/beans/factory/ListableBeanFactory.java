package com.shucai.springframework.beans.factory;

import com.shucai.springframework.beans.BeansException;

import java.util.Map;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface ListableBeanFactory extends BeanFactory {
    <T> Map<String, T> getBeanOfType(Class<T> type) throws BeansException;
    
    String[] getBeanDefinitionNames();
}
