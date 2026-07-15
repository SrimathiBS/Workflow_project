package com.workflow.service;

import com.workflow.model.Request;
import com.workflow.model.RequestStatus;

/**
 * A stricter rule: LEAVE requests always need a human; EXPENSE requests
 * still use the threshold. Having a second implementation is what proves
 * the ApprovalService abstraction is actually doing something useful.
 */
public class ManagerApprovalService implements ApprovalService {

    private static final double THRESHOLD = 5000.0;

    @Override
    public RequestStatus decide(Request request) {
        if ("LEAVE".equalsIgnoreCase(request.getType())) {
            return RequestStatus.ESCALATED;
        }
        return request.getAmount() < THRESHOLD ? RequestStatus.AUTO_APPROVED : RequestStatus.ESCALATED;
    }
}
