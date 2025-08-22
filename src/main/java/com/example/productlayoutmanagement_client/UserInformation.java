package com.example.productlayoutmanagement_client;

import lombok.Getter;
import lombok.Setter;

public class UserInformation {
    @Getter @Setter
    private static Long id;
    @Getter @Setter
    private static String login;
    @Getter @Setter
    private static String role;
    @Getter @Setter
    private static String token;
}
