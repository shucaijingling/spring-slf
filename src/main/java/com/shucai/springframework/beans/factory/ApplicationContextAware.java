package com.shucai.springframework.beans.factory;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.context.ApplicationContext;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface ApplicationContextAware extends Aware {
    
    void setApplicationContext(ApplicationContext applicationContext) throws BeansException;
}
