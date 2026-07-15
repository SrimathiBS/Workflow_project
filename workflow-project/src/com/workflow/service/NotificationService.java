package com.workflow.service;

import com.workflow.model.Request;
import com.workflow.model.RequestStatus;

/**
 * Reacts to a request's status changing. WorkflowService calls every
 * registered NotificationService whenever a status changes, without
 * knowing or caring what each one actually does with that event.
 *
 * (This interface is what's formally called the "Observer pattern.")
 */
public interface NotificationService {
    void notify(Request request, RequestStatus oldStatus, RequestStatus newStatus);
}
