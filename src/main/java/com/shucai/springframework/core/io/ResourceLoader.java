package com.shucai.springframework.core.io;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface ResourceLoader {
    
    String CLASSPATH_URL_PREFIX = "classpath:";
    
    Resource getResource(String location);
}
