package com.virendra.ai.agent.state.repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.virendra.ai.agent.state.dto.AgentStateResponse;

import org.springframework.stereotype.Repository;

/**
 * Level 7.5: In-Memory Agent State Repository.
 *
 * Purpose:
 *
 * Store workflow execution states in memory.
 *
 * We use ConcurrentHashMap because multiple
 * HTTP requests may access the repository.
 *
 * Important:
 *
 * Data is not persisted to a database.
 * All workflow states are lost on restart.
 */
@Repository
public class InMemoryAgentStateRepository {

    /**
     * Key:
     * Workflow ID
     *
     * Value:
     * Workflow state response
     */
    private final Map<String, AgentStateResponse> states =
            new ConcurrentHashMap<>();

    /**
     * Saves workflow state.
     *
     * @param state Workflow state to store
     */
    public void save(AgentStateResponse state) {

        states.put(state.workflowId(), state);
    }

    /**
     * Finds workflow state by ID.
     *
     * @param workflowId Unique workflow identifier
     * @return Optional workflow state
     */
    public Optional<AgentStateResponse> findById(String workflowId) {

        return Optional.ofNullable(states.get(workflowId));
    }
}
