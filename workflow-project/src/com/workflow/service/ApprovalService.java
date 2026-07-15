package com.workflow.service;

import com.workflow.model.Request;
import com.workflow.model.RequestStatus;

/**
 * Decides what should happen to a request. Different implementations =
 * different approval rules. WorkflowService only ever talks to this
 * interface, never to a specific rule directly, so you can plug in a
 * different rule without changing WorkflowService.
 *
 * (This interface + its implementations is what's formally called the
 * "Strategy pattern" if an interviewer asks for the design pattern name.)
 */
public interface ApprovalService {
    RequestStatus decide(Request request);
}
