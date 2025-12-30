package com.shucai.springframework.test.bean;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author 蔬菜精灵
 *
 */
public class UserDao {
    private static Map<String, String> hashMap = new HashMap<>();
    
    static {
        hashMap.put("10001", "蔬菜精灵1");
        hashMap.put("10002", "蔬菜精灵2");
        hashMap.put("10003", "蔬菜精灵3");
    }
    
    public String queryUserName(String uId) {
        return hashMap.get(uId);
    }
}
