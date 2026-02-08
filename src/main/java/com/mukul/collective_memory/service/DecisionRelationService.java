package com.mukul.collective_memory.service;

import com.mukul.collective_memory.entity.DecisionRelation;
import com.mukul.collective_memory.enums.DecisionRelationType;

import java.util.List;
import java.util.UUID;

public interface DecisionRelationService {

    DecisionRelation createRelation(
            UUID fromDecisionId,
            UUID toDecisionId,
            DecisionRelationType type,
            UUID createdBy
    );

    void removeRelation(UUID relationId);

    List<DecisionRelation> listRelations(UUID decisionId);
}
