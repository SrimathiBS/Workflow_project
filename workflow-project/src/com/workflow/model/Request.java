package com.workflow.model;

import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/**
 * Represents a single request moving through the workflow (e.g. an expense
 * claim or a leave request). Holds its own data AND enforces which status
 * changes are legal — that's what makes it a state machine, not just a
 * plain data class.
 */
public class Request {

    // Which transitions are legal from each status.
    private static final Map<RequestStatus, Set<RequestStatus>> LEGAL_TRANSITIONS = new EnumMap<>(RequestStatus.class);
    static {
        LEGAL_TRANSITIONS.put(RequestStatus.SUBMITTED, EnumSet.of(RequestStatus.UNDER_REVIEW));
        LEGAL_TRANSITIONS.put(RequestStatus.UNDER_REVIEW,
                EnumSet.of(RequestStatus.AUTO_APPROVED, RequestStatus.ESCALATED, RequestStatus.REJECTED));
        LEGAL_TRANSITIONS.put(RequestStatus.ESCALATED, EnumSet.of(RequestStatus.APPROVED, RequestStatus.REJECTED));
        LEGAL_TRANSITIONS.put(RequestStatus.AUTO_APPROVED, EnumSet.noneOf(RequestStatus.class)); // final
        LEGAL_TRANSITIONS.put(RequestStatus.APPROVED, EnumSet.noneOf(RequestStatus.class));       // final
        LEGAL_TRANSITIONS.put(RequestStatus.REJECTED, EnumSet.noneOf(RequestStatus.class));       // final
    }

    private final int id;
    private final String employeeName;
    private final double amount;
    private final String type; // "EXPENSE" or "LEAVE"
    private RequestStatus status;
    private final LocalDateTime createdAt;

    public Request(int id, String employeeName, double amount, String type) {
        this.id = id;
        this.employeeName = employeeName;
        this.amount = amount;
        this.type = type;
        this.status = RequestStatus.SUBMITTED;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getEmployeeName() { return employeeName; }
    public double getAmount() { return amount; }
    public String getType() { return type; }
    public RequestStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void transitionTo(RequestStatus newStatus) {
        Set<RequestStatus> allowed = LEGAL_TRANSITIONS.get(this.status);
        if (allowed == null || !allowed.contains(newStatus)) {
            throw new IllegalStateException(
                "Illegal transition: " + this.status + " -> " + newStatus);
        }
        this.status = newStatus;
    }

    @Override
    public String toString() {
        return String.format("Request#%d [%s, %s, amount=%.2f, status=%s]",
                id, employeeName, type, amount, status);
    }
}
