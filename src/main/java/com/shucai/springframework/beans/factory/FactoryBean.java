package com.shucai.springframework.beans.factory;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface FactoryBean<T> {
    
    T getObject() throws Exception;
    
    Class<?> getObjectType();
    
    boolean isSingleton();
}
