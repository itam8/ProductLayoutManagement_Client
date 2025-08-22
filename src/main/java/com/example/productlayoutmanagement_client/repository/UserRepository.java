package com.example.productlayoutmanagement_client.repository;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserRepository {
    private static final UserRepository INSTANCE = new UserRepository();

    public static UserRepository getInstance() { return INSTANCE; }

    public void login(String login, String password) throws Exception {
        ApiClient.login(login, password);
    }
}
