package com.ex01.security;

public class UserContext {
    private static final ThreadLocal<String> currentUser = new ThreadLocal<>();
    private static final ThreadLocal<String> currentRole = new ThreadLocal<>();

    public static void set(String u, String r){
        currentUser.set(u);
        currentRole.set(r);
    }

    public static String getCurrentUser(){
        return currentUser.get();
    }

    public static String getCurrentRole(){
        return currentRole.get();
    }

    public static void clear(){
        currentUser.remove();
        currentRole.remove();
    }
}
