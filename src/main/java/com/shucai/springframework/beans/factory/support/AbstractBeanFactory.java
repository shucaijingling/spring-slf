package com.shucai.springframework.beans.factory.support;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.config.BeanDefinition;
import com.shucai.springframework.beans.factory.config.BeanPostProcessor;
import com.shucai.springframework.beans.factory.config.ConfigurableBeanFactory;
import com.shucai.springframework.util.ClassUtils;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 蔬菜精灵
 *
 */
public abstract class AbstractBeanFactory extends DefaultSingletonBeanRegistry implements ConfigurableBeanFactory {
    
    private ClassLoader beanClassLoader = ClassUtils.getDefaultClassLoader();
    
    private final List<BeanPostProcessor> beanPostProcessors = new ArrayList<>();
    
    @Override
    public Object getBean(String name) throws BeansException {
        return doGetBean(name, null);
    }
    
    @Override
    public Object getBean(String name, Object... args) throws BeansException {
        return doGetBean(name, args);
    }
    
    @Override
    public <T> T getBean(String name, Class<T> requiredType) throws BeansException {
        return (T) getBean(name);
    }
    
    private <T> T doGetBean(String name, Object[] args) throws BeansException {
        Object bean = getSingleton(name);
        if (bean != null) {
            return (T) bean;
        }
        BeanDefinition beanDefinition = getBeanDefinition(name);
        return (T) createBean(name, beanDefinition, args);
    }
    
    protected abstract Object createBean(String name, BeanDefinition beanDefinition, Object[] args) throws BeansException;
    
    protected abstract BeanDefinition getBeanDefinition(String name) throws BeansException;
    
    @Override
    public void addBeanPostProcessor(BeanPostProcessor beanPostProcessor) {
        this.beanPostProcessors.remove(beanPostProcessor);
        this.beanPostProcessors.add(beanPostProcessor);
    }
    
    public List<BeanPostProcessor> getBeanPostProcessors() {
        return beanPostProcessors;
    }
    
    public ClassLoader getBeanClassLoader() {
        return this.beanClassLoader;
    }
}
