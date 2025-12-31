package com.shucai.springframework.beans.factory.support;

import cn.hutool.core.util.StrUtil;
import com.shucai.springframework.beans.BeansException;
import com.shucai.springframework.beans.factory.DisposableBean;

import java.lang.reflect.Method;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class DisposableBeanAdapter implements DisposableBean {
    
    private final Object bean;
    private final String beanName;
    private String destroyMethodName;
    
    public DisposableBeanAdapter(Object bean, String beanName, String destroyMethodName) {
        this.bean = bean;
        this.beanName = beanName;
        this.destroyMethodName = destroyMethodName;
    }
    
    @Override
    public void destroy() throws Exception {
        if (bean instanceof DisposableBean) {
            ((DisposableBean) bean).destroy();
        }
        
        if (StrUtil.isNotEmpty(destroyMethodName) && !(bean instanceof DisposableBean && "destrtroy".equals(destroyMethodName))) {
            Method destroyMethod = bean.getClass().getMethod(destroyMethodName);
            if (null == destroyMethod) {
                throw new BeansException("Couldn't find a destroy method named '" + destroyMethodName + "' on bean with name '" + beanName + "'");
            }
            destroyMethod.invoke(bean);
        }
    }
}
