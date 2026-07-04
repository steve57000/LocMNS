package edu.steve.java_spring.service.notification;

import edu.steve.java_spring.dao.NotificationDao;
import edu.steve.java_spring.model.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificationServiceImpl implements NotificationService {

    protected NotificationDao notificationDao;

    @Autowired
    public NotificationServiceImpl(NotificationDao notificationDao) {
        this.notificationDao = notificationDao;
    }

    @Override
    public List<Notification> findAllNotifications() {
        return notificationDao.findAll();
    }

    @Override
    public Notification findNotificationById(Integer id) {
        Optional<Notification> notification = notificationDao.findById(id);
        return notification.orElse(null);
    }

    @Override
    public Notification createNotification(Notification notification) {
        return notificationDao.save(notification);
    }

    @Override
    public Notification updateNotification(Integer id, Notification notification) {
        if (notificationDao.existsById(id)) {
            notification.setNotificationId(id);
            return notificationDao.save(notification);
        }
        return null;
    }

    @Override
    public boolean deleteNotification(Integer id) {
        if (notificationDao.existsById(id)) {
            notificationDao.deleteById(id);
            return true;
        }
        return false;
    }
}
