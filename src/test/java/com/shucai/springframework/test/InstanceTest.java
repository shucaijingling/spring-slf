package com.shucai.springframework.test;

import com.shucai.springframework.test.bean.UserService;
import net.sf.cglib.proxy.Enhancer;
import net.sf.cglib.proxy.NoOp;
import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class InstanceTest {
    
    @Test
    public void test_newInstance() throws InstantiationException, IllegalAccessException {
        UserService userService = UserService.class.newInstance();
        System.out.println(userService);
    }
    
    @Test
    public void test_constructor() throws InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Class<UserService> clazz = UserService.class;
        Constructor<UserService> declaredConstructor = clazz.getDeclaredConstructor(String.class);
        UserService userService = declaredConstructor.newInstance("shucai");
        System.out.println(userService);
    }
    
    @Test
    public void test_parameterTypes() throws InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Class<UserService> clazz = UserService.class;
        Constructor<?>[] declaredConstructors = clazz.getDeclaredConstructors();
        Constructor<?> declaredConstructor = declaredConstructors[0];
        Constructor<UserService> ctor = clazz.getDeclaredConstructor(declaredConstructor.getParameterTypes());
        UserService userService = ctor.newInstance("蔬菜精灵");
        System.out.println(userService);
    }
    
    @Test
    public void test_cglib() throws InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(UserService.class);
        enhancer.setCallback(new NoOp() {
            @Override
            public int hashCode() {
                return super.hashCode();
            }
        });
        Object object = enhancer.create(new Class[]{String.class}, new Object[]{"蔬菜精灵"});
        System.out.println(object);
    }
}
