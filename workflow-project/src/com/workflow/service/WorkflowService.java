package com.workflow.service;

import com.workflow.model.Request;
import com.workflow.model.RequestStatus;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The main service — this is the class Main.java actually talks to.
 * It does three jobs:
 *   1. Storage — holds all requests in a LinkedHashMap (Java Collections
 *      Framework standing in for a database; keyed by id like a primary
 *      key would be, keeps insertion order for listing).
 *   2. Orchestration — moves a request through its states and asks the
 *      injected ApprovalService what the decision should be.
 *   3. Notification fan-out — tells every registered NotificationService
 *      when a status changes.
 *
 * The ApprovalService and NotificationServices are passed in via the
 * constructor / addNotificationService() (dependency injection) rather
 * than hardcoded — that's what lets you swap AutoApprovalService for
 * ManagerApprovalService from Main.java without touching this file.
 */
public class WorkflowService {

    private final Map<Integer, Request> requests = new LinkedHashMap<>();
    private int nextId = 1;

    private final ApprovalService approvalService;
    private final List<NotificationService> notificationServices = new ArrayList<>();

    public WorkflowService(ApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    public void addNotificationService(NotificationService service) {
        notificationServices.add(service);
    }

    /** Creates a new request in SUBMITTED state and stores it. */
    public Request submitRequest(String employeeName, double amount, String type) {
        Request request = new Request(nextId++, employeeName, amount, type);
        requests.put(request.getId(), request);
        return request;
    }

    /**
     * Runs one request through the workflow:
     *   SUBMITTED -> UNDER_REVIEW -> (decision from ApprovalService)
     * then notifies every registered NotificationService.
     */
    public void processRequest(Request request) {
        RequestStatus oldStatus = request.getStatus();
        request.transitionTo(RequestStatus.UNDER_REVIEW);

        RequestStatus decision = approvalService.decide(request);
        request.transitionTo(decision);

        for (NotificationService service : notificationServices) {
            service.notify(request, oldStatus, decision);
        }
    }

    public List<Request> getAllRequests() {
        return new ArrayList<>(requests.values());
    }

    public List<Request> getPendingRequests() {
        List<Request> pending = new ArrayList<>();
        for (Request r : requests.values()) {
            if (r.getStatus() == RequestStatus.SUBMITTED) {
                pending.add(r);
            }
        }
        return pending;
    }
}
