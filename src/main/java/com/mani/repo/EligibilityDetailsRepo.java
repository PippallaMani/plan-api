package com.mani.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mani.entity.EligibilityDetails;

public interface EligibilityDetailsRepo extends JpaRepository<EligibilityDetails, Integer> {

	@Query("select distinct(planName) from EligibilityDetails")
	public List<String> findPlanNames();
	
	@Query("select distinct(planStatus) from EligibilityDetails")
	public List<String> findPlanStatus();
	
	
	 @Query("SELECT e FROM EligibilityDetails e " +
	           "WHERE (:planName IS NULL OR LOWER(e.planName) LIKE LOWER(CONCAT('%', :planName, '%'))) " +
	           "AND (:planStatus IS NULL OR e.planStatus = :planStatus) " +
	           "AND (:planStartDate IS NULL OR e.planStartDate = :planStartDate) " +
	           "AND (:planEndDate IS NULL OR e.planEndDate = :planEndDate)")
	    List<EligibilityDetails> findAllByDynamicQuery( String planName,
	                                                   String planStatus,
	                                                   LocalDate planStartDate,
	                                                   LocalDate planEndDate);
}
