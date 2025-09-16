package com.mani.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.mani.entity.EligibilityDetails;
import com.mani.repo.EligibilityDetailsRepo;
import com.mani.request.SearchRequest;
import com.mani.response.SearchResponse;

@Service
public class ReportServiceImpl implements ReportService {
	@Autowired
	 private EligibilityDetailsRepo eligibilityDetailsRepo;

	@Override
	public List<String> getUniquePlanNames() {
		return eligibilityDetailsRepo.findPlanNames();
	}

	@Override
	public List<String> getUniquePlanStatus() {
		return eligibilityDetailsRepo.findPlanStatus();
	}

	@Override
	public List<SearchResponse> search(SearchRequest request) {
		List<SearchResponse> response = new ArrayList();
		EligibilityDetails queryBuilder = new EligibilityDetails();

		String planName = request.getPlanName();
		if (planName != null && !planName.equals("")) {
			queryBuilder.setPlanName(planName);
		}

		String planStatus = request.getPlanStatus();
		if (planStatus != null && !planStatus.equals("")) {
			queryBuilder.setPlanStatus(planStatus);
		}

		LocalDate planStartDate = request.getPlanStartDate();
		if (planStartDate != null) {
			queryBuilder.setPlanStartDate(planStartDate);
		}

		LocalDate planEndDate = request.getPlanEnDate();
		if (planEndDate != null) {
			queryBuilder.setPlanEndDate(planEndDate);

		}

//	    Example<EligibilityDetails> example = Example.of(queryBuilder);
//		List<EligibilityDetails> entities = eligibilityDetailsRepo.findAll(example);
		List<EligibilityDetails> entities = eligibilityDetailsRepo.findAllByDynamicQuery(
				queryBuilder.getPlanName(),
				queryBuilder.getPlanStatus(), queryBuilder.getPlanStartDate(),
				queryBuilder.getPlanEndDate());
		for (EligibilityDetails enitity : entities) {

			SearchResponse sr = new SearchResponse();
			BeanUtils.copyProperties(enitity, sr);
			response.add(sr);
		}
		return response;

	}

	/*
	 * @Override public void generateExcel(HttpServletResponse response) { // TODO
	 * Auto-generated method stub
	 * 
	 * }
	 * 
	 * @Override public void generatePdf(HttpServletResponse response) { // TODO
	 * Auto-generated method stub
	 * 
	 * }
	 * 
	 * 
	 */
}