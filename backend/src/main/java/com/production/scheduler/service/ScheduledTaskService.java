package com.production.scheduler.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ScheduledTaskService {
    @Autowired
    private DeliveryAlertService deliveryAlertService;
    @Autowired
    private SchedulerService schedulerService;

    @Scheduled(fixedRate = 60000)
    public void checkDeliveryDates() {
        deliveryAlertService.checkDeliveryAlerts();
    }

    @Scheduled(fixedRate = 300000)
    public void autoScheduleOrders() {
        schedulerService.autoSchedule();
    }
}
