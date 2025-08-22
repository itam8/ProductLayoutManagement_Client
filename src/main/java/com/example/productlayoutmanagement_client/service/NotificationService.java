package com.example.productlayoutmanagement_client.service;

import com.example.productlayoutmanagement_client.dto.NotificationDto;
import com.example.productlayoutmanagement_client.repository.NotificationRepository;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class NotificationService {
    private static final NotificationService INSTANCE = new NotificationService();
    private final NotificationRepository notificationRepository = NotificationRepository.getInstance();

    public static NotificationService getInstance() { return INSTANCE; }

    public List<NotificationDto> getNotifications() throws Exception {
        return notificationRepository.getNotifications();
    }
}
