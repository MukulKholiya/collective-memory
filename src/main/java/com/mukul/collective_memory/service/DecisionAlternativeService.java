package com.mukul.collective_memory.service;

import com.mukul.collective_memory.entity.DecisionAlternative;

import java.util.List;
import java.util.UUID;

public interface DecisionAlternativeService {

    DecisionAlternative addAlternative(
            UUID decisionId,
            String title,
            String description,
            String pros,
            String cons,
            UUID createdBy
    );

    DecisionAlternative updateAlternative(
            UUID alternativeId,
            String title,
            String description,
            String pros,
            String cons,
            UUID updatedBy
    );

    void selectAlternative(UUID alternativeId, UUID selectedBy);

    List<DecisionAlternative> listDecisionAlternatives(UUID decisionId);
}
