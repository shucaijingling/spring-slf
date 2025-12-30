package com.shucai.springframework.context.support;

import com.shucai.springframework.beans.factory.support.DefaultListableBeanFactory;
import com.shucai.springframework.beans.factory.xml.XmlBeanDefinitionReader;

/**
 *
 * @author 蔬菜精灵
 *
 */
public abstract class AbstractXmlApplicationContext extends AbstractRefreshableApplicationConext{
    
    @Override
    protected void loadBeanDefinitions(DefaultListableBeanFactory beanFactory) {
        XmlBeanDefinitionReader beandefinitionReader = new XmlBeanDefinitionReader(beanFactory, this);
        String[] configLocations = getConfigLocations();
        if (null != configLocations) {
            beandefinitionReader.loadBeanDefinitions(configLocations);
        }
    }
    
    protected abstract String[] getConfigLocations();
}
