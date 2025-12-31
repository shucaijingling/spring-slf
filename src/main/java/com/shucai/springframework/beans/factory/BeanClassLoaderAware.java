package com.shucai.springframework.beans.factory;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface BeanClassLoaderAware extends Aware {
    
    void setbeanClassLoader(ClassLoader classLoader);
}
