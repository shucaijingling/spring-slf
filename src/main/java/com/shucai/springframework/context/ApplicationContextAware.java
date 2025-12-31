package com.shucai.springframework.context;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.Aware;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface ApplicationContextAware extends Aware {
    
    void setApplicationContext(ApplicationContext applicationContext) throws BeansException;
}
