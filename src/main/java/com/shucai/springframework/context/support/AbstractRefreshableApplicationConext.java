package com.shucai.springframework.context.support;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.ConfigurableListableBeanFactory;
import com.shucai.springframework.beans.factory.support.DefaultListableBeanFactory;

/**
 *
 * @author 蔬菜精灵
 *
 */
public abstract class AbstractRefreshableApplicationConext extends AbstractApplicationContext {
    private DefaultListableBeanFactory beanFactory;
    
    @Override
    protected void refreshBeanFactory() throws BeansException {
        DefaultListableBeanFactory beanFactory = createBeanFactory();
        loadBeanDefinitions(beanFactory);
        this.beanFactory = beanFactory;
    }
    
    protected abstract void loadBeanDefinitions(DefaultListableBeanFactory beanFactory);
    
    private DefaultListableBeanFactory createBeanFactory() {
        return new DefaultListableBeanFactory();
    }
    
    @Override
    protected ConfigurableListableBeanFactory getBeanFactory() {
        return beanFactory;
    }
}
