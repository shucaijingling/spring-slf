package com.shucai.springframework.test.event;

import com.shucai.springframework.context.ApplicationListener;
import com.shucai.springframework.context.event.ContextClosedEvent;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class ContextClosedEventListener implements ApplicationListener<ContextClosedEvent> {
    @Override
    public void onApplicationEvent(ContextClosedEvent event) {
    
    }
}
