package com.shucai.springframework.context.event;

import com.shucai.springframework.context.ApplicationEvent;
import com.shucai.springframework.context.ApplicationListener;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface ApplicationEventMulticaster {
    
    void addApplicationListener(ApplicationListener<?> listener);
    
    void removeApplicationListener(ApplicationListener<?> listener);
    
    void multicastEvent(ApplicationEvent event);
}
