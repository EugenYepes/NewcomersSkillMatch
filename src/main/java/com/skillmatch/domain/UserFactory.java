package com.skillmatch.domain;

public class UserFactory {

    public static User createUser(String email, String name, String password, Role role) {
        return new User(email, name, password, role);
    }
    
    public static User createUser(String email, String name, String password, String roleStr) {
        Role role = Role.valueOf(roleStr.toUpperCase());
        return createUser(email, name, password, role);
    }
}
