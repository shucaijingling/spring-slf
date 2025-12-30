package com.shucai.springframework.core.io;

import java.io.IOException;
import java.io.InputStream;

/**
 *
 * @author 蔬菜精灵
 *
 */
public interface Resource {
    
    InputStream getInputStream() throws IOException;
}
