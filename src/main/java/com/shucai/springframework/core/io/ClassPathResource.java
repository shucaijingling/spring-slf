package com.shucai.springframework.core.io;

import cn.hutool.core.lang.Assert;
import com.shucai.springframework.util.ClassUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystemNotFoundException;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class ClassPathResource implements Resource{
    private final String path;
    
    private ClassLoader classLoader;
    
    public ClassPathResource(String path) {
        this(path, null);
    }
    
    public ClassPathResource(String path, ClassLoader classLoader) {
        Assert.notNull(path, "Path must not be null");
        this.path = path;
        this.classLoader = classLoader != null ? classLoader : ClassUtils.getDefaultClassLoader();
    }
    
    @Override
    public InputStream getInputStream() throws IOException {
        InputStream is = classLoader.getResourceAsStream(path);
        if (is == null) {
            throw new FileSystemNotFoundException("Could not open InputStream for path [" + path + "]");
        }
        return is;
    }
    
    
}
