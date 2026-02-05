package com.example.vibely.repository;

import com.example.vibely.model.User;

import java.util.HashMap;
import java.util.Map;

public class UseRepositoty {

    // Dummy Database
    private Map<Long, User> users = new HashMap<>();

    private static Long currentId = 0L;

    // Auto increment id
    public User addUser(User user){
        Long id = ++currentId;
        user.setId(id);
        users.put(id, user);
        return users.get(id);
    }
}
