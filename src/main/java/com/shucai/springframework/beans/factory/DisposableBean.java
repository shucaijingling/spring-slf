package com.shucai.springframework.beans.factory;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface DisposableBean {
    
    void destroy() throws Exception;
}
