package com.example.productlayoutmanagement_client.repository;

import com.example.productlayoutmanagement_client.dto.NotificationDto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class NotificationRepository {
    private static final NotificationRepository INSTANCE = new NotificationRepository();

    public static NotificationRepository getInstance() { return INSTANCE; }

    public List<NotificationDto> getNotifications() throws Exception {
        return ApiClient.getNotifications();
    }
}
