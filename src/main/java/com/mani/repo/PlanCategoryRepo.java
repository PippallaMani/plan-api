package com.mani.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mani.entity.PlanCategory;

public interface PlanCategoryRepo extends JpaRepository<PlanCategory, Integer> {

}
