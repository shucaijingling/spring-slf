package com.shucai.springframework.context.support;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.ApplicationContextAware;
import com.shucai.springframework.beans.factory.config.BeanPostProcessor;
import com.shucai.springframework.context.ApplicationContext;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class ApplicationContextAwareProcessor implements BeanPostProcessor {
    
    private final ApplicationContext applicationContext;
    
    public ApplicationContextAwareProcessor(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }
    
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        if (bean instanceof ApplicationContextAware) {
            ((ApplicationContextAware) bean).setApplicationContext(applicationContext);
        }
        return bean;
    }
    
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        return bean;
    }
}
