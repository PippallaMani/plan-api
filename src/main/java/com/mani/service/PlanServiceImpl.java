package com.mani.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mani.entity.Plan;
import com.mani.entity.PlanCategory;
import com.mani.repo.PlanCategoryRepo;
import com.mani.repo.PlanRepo;
@Service
public class PlanServiceImpl implements PlanService {

	@Autowired
	private PlanRepo planRepo;
	
	@Autowired
	private PlanCategoryRepo planCategoryRepo;

	@Override
	public Map<Integer, String> getPlanCategories() {

		List<PlanCategory> categories = planCategoryRepo.findAll();
		Map<Integer, String> CategoryMap = new HashMap();
		categories.forEach(category -> {
			CategoryMap.put(category.getCategoryId(), category.getCategoryName());
		});
		return CategoryMap;
	}

	@Override
	public boolean savePlan(Plan plan) {
		Plan saved = planRepo.save(plan);
//		if (saved.getPlanId() != null) {
//			return true;
//		} else {
//			return false;
//		}

//		return saved.getPlanId() != null ? true : false;

		return saved.getPlanId() != null;

	}

	@Override
	public List<Plan> getAllPlans() {
		
		return planRepo.findAll();
	}

	@Override
	public Plan getPlanById(Integer planId) {

		Optional<Plan> findById = planRepo.findById(planId);
		if (findById.isPresent()) {
			return findById.get();
		}
		return null;
	}

	@Override
	public boolean updatePlan(Plan plan) {
		 Plan saved = planRepo.save(plan);
		return saved.getPlanId() != null;
	}

//	 @Override
//		public boolean updatePlan(Plan plan) {
//			// First, check if the plan with the given ID exists in the database
//			Optional<Plan> existingPlanOpt = planRepo.findById(plan.getPlanId());
//
//			if (existingPlanOpt.isPresent()) {
//				Plan existingPlan = existingPlanOpt.get();
//
//				// Update the fields of the existing plan with the new data
//				existingPlan.setPlanName(plan.getPlanName());
//				// Add other fields you want to update here...
//
//				// Save the updated entity
//				planRepo.save(existingPlan);
//
//				return true; // Indicates the update was successful
//			} else {
//				// Plan with the given ID does not exist
//				return false;
//			}
//		}
	
	@Override
	public boolean deletePlanById(Integer planId) {
		boolean status = false;
		try {
			planRepo.deleteById(planId);
			status = true;
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}

		return status;
	}

	@Override
	public boolean planStatusChange(Integer planId, String status) {
		Optional<Plan> findById = planRepo.findById(planId);
		if (findById.isPresent()) {
			Plan plan = findById.get();
			plan.setActiveSw(status);
			planRepo.save(plan);
			return true;
		}
		return false;
	}

}
