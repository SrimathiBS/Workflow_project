package com.workflow.model;

/**
 * The states a Request can be in.
 * SUBMITTED -> UNDER_REVIEW -> (AUTO_APPROVED | ESCALATED | REJECTED)
 * ESCALATED -> (APPROVED | REJECTED)
 */
public enum RequestStatus {
    SUBMITTED,
    UNDER_REVIEW,
    AUTO_APPROVED,
    ESCALATED,
    APPROVED,
    REJECTED
}
