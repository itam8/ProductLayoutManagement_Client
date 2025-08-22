package com.example.productlayoutmanagement_client.service;

import com.example.productlayoutmanagement_client.repository.UserRepository;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserService {
    private static final UserService INSTANCE = new UserService();
    private final UserRepository userRepository = UserRepository.getInstance();

    public static UserService getInstance() { return INSTANCE; }

    public void login(String login, String password) throws Exception {
        userRepository.login(login, password);
    }
}
