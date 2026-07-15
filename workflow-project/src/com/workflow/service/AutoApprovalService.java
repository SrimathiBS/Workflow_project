package com.workflow.service;

import com.workflow.model.Request;
import com.workflow.model.RequestStatus;

/** Simple threshold rule: small amounts auto-approve, larger ones escalate. */
public class AutoApprovalService implements ApprovalService {

    private static final double THRESHOLD = 5000.0;

    @Override
    public RequestStatus decide(Request request) {
        if (request.getAmount() < THRESHOLD) {
            return RequestStatus.AUTO_APPROVED;
        }
        return RequestStatus.ESCALATED;
    }
}
