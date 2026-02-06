package com.gaurav.projects.lovableclone.repository;

import com.gaurav.projects.lovableclone.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlanRepo extends JpaRepository<Plan,Long> {
    Optional<Plan> findByStripePriceId(String id);
}
