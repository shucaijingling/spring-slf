package com.shucai.springframework.beans;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class BeansException extends Throwable {
    
    public BeansException(String msg, Exception e) {
        super(msg, e);
    }
    
    public BeansException(String msg) {
        super(msg);
    }
}
