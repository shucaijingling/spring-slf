package com.shucai.springframework.context.support;

import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.ConfigurableListableBeanFactory;
import com.shucai.springframework.beans.factory.config.BeanFactoryPostProcessor;
import com.shucai.springframework.beans.factory.config.BeanPostProcessor;
import com.shucai.springframework.context.ConfigurableApplicationContext;
import com.shucai.springframework.core.io.DefaultResourceLoader;

import java.util.Map;

/**
 *
 * @author 蔬菜精灵
 *
 */
public abstract class AbstractApplicationContext extends DefaultResourceLoader implements ConfigurableApplicationContext {
    
    @Override
    public void refresh() throws BeansException {
        refreshBeanFactory();
        
        ConfigurableListableBeanFactory beanFactory = getBeanFactory();
        
        beanFactory.addBeanPostProcessor(new ApplicationContextAwareProcessor(this));
        
        invokeBeanFactoryPostProcessors(beanFactory);
        
        registryBeanPostProcessors(beanFactory);
        
        beanFactory.preInstantiationSingletons();
    }
    
    private void registryBeanPostProcessors(ConfigurableListableBeanFactory beanFactory) {
        Map<String, BeanPostProcessor> beanPostProcessorMap = beanFactory.getBeanOfType(BeanPostProcessor.class);
        for (BeanPostProcessor beanPostProcessor : beanPostProcessorMap.values()) {
            beanFactory.addBeanPostProcessor(beanPostProcessor);
        }
    }
    
    private void invokeBeanFactoryPostProcessors(ConfigurableListableBeanFactory beanFactory) {
        Map<String, BeanFactoryPostProcessor> beanFactoryPostProcessorMap = beanFactory.getBeanOfType(BeanFactoryPostProcessor.class);
        for (BeanFactoryPostProcessor beanFactoryPostProcessor : beanFactoryPostProcessorMap.values()) {
            beanFactoryPostProcessor.postProcessBeanFactory(beanFactory);
        }
    }
    
    protected abstract ConfigurableListableBeanFactory getBeanFactory();
    
    protected abstract void refreshBeanFactory() throws BeansException;
    
    @Override
    public <T> Map<String, T> getBeanOfType(Class<T> type) throws BeansException {
        return getBeanFactory().getBeanOfType(type);
    }
    
    @Override
    public String[] getBeanDefinitionNames() {
        return getBeanFactory().getBeanDefinitionNames();
    }
    
    @Override
    public Object getBean(String name) throws BeansException {
        return getBeanFactory().getBean(name);
    }
    
    @Override
    public Object getBean(String name, Object... args) throws BeansException {
        return getBeanFactory().getBean(name, args);
    }
    
    @Override
    public <T> T getBean(String name, Class<T> requiredType) throws BeansException {
        return getBeanFactory().getBean(name, requiredType);
    }
    
    @Override
    public void registerShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread(this::close));
    }
    
    @Override
    public void close() {
        getBeanFactory().destroySingleton();
    }
}
