package com.mukul.collective_memory.repository;

import com.mukul.collective_memory.entity.DecisionRelation;
import com.mukul.collective_memory.enums.DecisionRelationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DecisionRelationRepository extends JpaRepository<DecisionRelation,UUID> {

}
