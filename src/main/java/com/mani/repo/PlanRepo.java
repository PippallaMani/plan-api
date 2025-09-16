package com.mani.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mani.entity.Plan;

public interface PlanRepo extends JpaRepository<Plan, Integer> {

}
