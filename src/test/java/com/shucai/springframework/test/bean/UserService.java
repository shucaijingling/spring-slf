package com.shucai.springframework.test.bean;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class UserService {
    private String name;
    
    public UserService(String name) {
        this.name = name;
    }
    
    public void queryUserInfo() {
        System.out.println("查询用户信息: " + name);
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("").append(name);
        return sb.toString();
    }
}
