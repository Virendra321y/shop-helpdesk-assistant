package com.virendra.ai.agent.approval.service;

import java.util.UUID;

import com.virendra.ai.agent.approval.dto.ApprovalRequest;
import com.virendra.ai.agent.approval.dto.ApprovalDecision;
import com.virendra.ai.agent.approval.dto.ApprovalResponse;

import com.virendra.ai.agent.approval.repository.InMemoryApprovalRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Level 7.7: Human Approval Workflow Service.
 *
 * Responsibilities:
 *
 * 1. Create approval requests.
 * 2. Store pending approval state.
 * 3. Accept human decisions.
 * 4. Simulate approved cancellation.
 * 5. Prevent repeated decisions.
 *
 * Important:
 *
 * No real order is cancelled.
 * This is a learning simulation.
 */
@Service
public class ApprovalService {

    /**
     * Inject approval repository.
     */
    @Autowired
    private InMemoryApprovalRepository repository;

    /**
     * Create a cancellation approval request.
     *
     * @param request Customer cancellation request
     * @return Pending approval response
     */
    public ApprovalResponse createRequest(ApprovalRequest request) {

        /*
         * Generate unique approval ID.
         */
        String approvalId = UUID.randomUUID().toString();

        /*
         * Create pending approval state.
         *
         * No cancellation happens here.
         */
        ApprovalResponse response = new ApprovalResponse(
                approvalId,
                request.orderId(),
                "PENDING_APPROVAL",
                "Cancellation request is waiting for human approval"
        );

        /*
         * Save pending request.
         */
        repository.save(response);

        return response;
    }

    /**
     * Process human approval decision.
     *
     * @param approvalId Approval request identifier
     * @param decision Human decision
     * @return Updated approval response
     */
    public ApprovalResponse processDecision(
            String approvalId,
            ApprovalDecision decision) {

        /*
         * STEP 1: Find approval request.
         */
        ApprovalResponse existing = repository.findById(approvalId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Approval request not found"
                        )
                );

        /*
         * STEP 2: Allow decisions only
         * when request is pending.
         */
        if (!"PENDING_APPROVAL".equals(existing.status())) {

            throw new IllegalStateException(
                    "Approval request already processed"
            );
        }

        /*
         * STEP 3: Handle rejection.
         *
         * No cancellation happens.
         */
        if ("REJECT".equals(decision.decision())) {

            ApprovalResponse rejected = new ApprovalResponse(
                    approvalId,
                    existing.orderId(),
                    "REJECTED",
                    "Cancellation request rejected"
            );

            repository.save(rejected);

            return rejected;
        }

        /*
         * STEP 4: Handle approval.
         *
         * Simulate cancellation only.
         *
         * No database or external order service
         * is modified.
         */
        ApprovalResponse approved = new ApprovalResponse(
                approvalId,
                existing.orderId(),
                "CANCELLED_SIMULATED",
                "Human approved cancellation; simulation completed"
        );

        repository.save(approved);

        return approved;
    }

    /**
     * Retrieve approval workflow state.
     *
     * @param approvalId Approval request identifier
     * @return Stored approval response
     */
    public ApprovalResponse getStatus(String approvalId) {

        return repository.findById(approvalId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Approval request not found"
                        )
                );
    }
}
