package com.mukul.collective_memory.service;

import com.mukul.collective_memory.entity.DecisionStatusHistory;

import java.util.List;
import java.util.UUID;

public interface DecisionStatusHistoryService {

    List<DecisionStatusHistory> getDecisionHistory(UUID decisionId);
}
