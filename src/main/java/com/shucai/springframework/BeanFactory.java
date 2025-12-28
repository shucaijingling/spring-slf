package com.shucai.springframework;

import com.shucai.springframework.beans.BeansException;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface BeanFactory {
    
    Object getBean(String name) throws BeansException;
}