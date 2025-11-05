package com.yorbisapp.service.security;

import com.yorbisapp.entity.CoreEntities.User;


public class UserPrincipal {
    private final User user;

    public UserPrincipal(User user) {
        this.user = user;
    }

    public String getEmail() {
        return user.getEmail();
    }

    public String getUserGuid() {
        return user.getUserGuid();
    }
}
