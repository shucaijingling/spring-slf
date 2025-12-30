package com.shucai.springframework.context.support;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class ClassPathXmlApplicationContext extends AbstractXmlApplicationContext {
    private String[] configLocations;
    
    public ClassPathXmlApplicationContext() {
    }
    
    public ClassPathXmlApplicationContext(String configLocation) {
        this(new String[]{configLocation});
    }
    
    public ClassPathXmlApplicationContext(String[] configLocations) {
        this.configLocations = configLocations;
        refresh();
    }
    
    @Override
    protected String[] getConfigLocations() {
        return configLocations;
    }
}
