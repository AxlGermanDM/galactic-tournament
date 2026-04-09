package com.mornign.value.ms.infrastructure.persistence.repository;

import com.mornign.value.ms.infrastructure.persistence.entity.Combat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CombatRepository extends JpaRepository<Combat, Long> {
}
