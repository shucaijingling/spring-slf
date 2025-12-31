package com.shucai.springframework.beans.factory;

import com.shucai.springframework.beans.BeansException;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface InitializingBean {
    void afterPropertiesSet() throws BeansException;
}
