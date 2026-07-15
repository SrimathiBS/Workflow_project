package com.workflow.service;

import com.workflow.model.Request;
import com.workflow.model.RequestStatus;

/** Simplest possible notifier — prints the state change to the console. */
public class ConsoleNotificationService implements NotificationService {

    @Override
    public void notify(Request request, RequestStatus oldStatus, RequestStatus newStatus) {
        System.out.printf("[NOTIFY] Request #%d (%s): %s -> %s%n",
                request.getId(), request.getEmployeeName(), oldStatus, newStatus);
    }
}
