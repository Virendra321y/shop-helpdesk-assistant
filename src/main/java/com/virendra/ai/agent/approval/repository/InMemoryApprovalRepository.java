package com.virendra.ai.agent.approval.repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.virendra.ai.agent.approval.dto.ApprovalResponse;

import org.springframework.stereotype.Repository;

/**
 * In-memory repository for approval requests.
 *
 * Stores approval workflow state.
 *
 * Important:
 *
 * Data is lost when the application restarts.
 * This repository is intended for learning.
 */
@Repository
public class InMemoryApprovalRepository {

    /**
     * Key:
     * Approval ID
     *
     * Value:
     * Approval workflow response
     */
    private final Map<String, ApprovalResponse> approvals =
            new ConcurrentHashMap<>();

    /**
     * Save approval request.
     */
    public void save(ApprovalResponse response) {

        approvals.put(response.approvalId(), response);
    }

    /**
     * Find approval request by ID.
     */
    public Optional<ApprovalResponse> findById(String approvalId) {

        return Optional.ofNullable(approvals.get(approvalId));
    }
}
