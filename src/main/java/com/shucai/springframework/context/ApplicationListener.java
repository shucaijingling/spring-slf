package com.shucai.springframework.context;

import java.util.EventListener;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface ApplicationListener<E extends ApplicationEvent> extends EventListener {
    
    void onApplicationEvent(E event);
}
