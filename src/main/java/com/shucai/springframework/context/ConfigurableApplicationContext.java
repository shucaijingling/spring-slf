package com.shucai.springframework.context;

import com.shucai.springframework.beans.BeansException;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface ConfigurableApplicationContext extends ApplicationContext{
    
    void refresh() throws BeansException;
    
    void registerShutdownHook();
    
    void close();
}
