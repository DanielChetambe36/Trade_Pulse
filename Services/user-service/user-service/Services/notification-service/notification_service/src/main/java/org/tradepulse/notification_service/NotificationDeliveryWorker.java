package org.tradepulse.notification_service;

public interface NotificationDeliveryWorker {

    void processPendingDeliveries();

    void processRetryableDeliveries();
}