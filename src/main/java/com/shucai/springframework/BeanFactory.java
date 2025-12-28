package com.shucai.springframework;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class BeanFactory {
    
    private Map<String, BeanDefinition> beanDefinitionMap = new ConcurrentHashMap<>();
    
    public Object getBean(String beanName) {
        return beanDefinitionMap.get(beanName).getBean();
    }
    
    public void registerBeanDefinition(String beanName, BeanDefinition beanDefinition) {
        beanDefinitionMap.put(beanName, beanDefinition);
    }
}