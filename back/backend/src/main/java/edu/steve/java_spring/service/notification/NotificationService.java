package edu.steve.java_spring.service.notification;

import edu.steve.java_spring.model.Notification;
import java.util.List;

public interface NotificationService {
    List<Notification> findAllNotifications();
    Notification findNotificationById(Integer id);
    Notification createNotification(Notification notification);
    Notification updateNotification(Integer id, Notification notification);
    boolean deleteNotification(Integer id);
}
