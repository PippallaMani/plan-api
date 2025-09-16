package com.mani.request;

import java.time.LocalDate;

public class SearchRequest {
	private String planName;
	private String planStatus;
	private LocalDate planStartDate;
	private LocalDate planEnDate;

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getPlanStatus() {
		return planStatus;
	}

	public void setPlanStatus(String planStatus) {
		this.planStatus = planStatus;
	}

	public LocalDate getPlanStartDate() {
		return planStartDate;
	}

	public void setPlanStartDate(LocalDate planStartDate) {
		this.planStartDate = planStartDate;
	}

	public LocalDate getPlanEnDate() {
		return planEnDate;
	}

	public void setPlanEnDate(LocalDate planEnDate) {
		this.planEnDate = planEnDate;
	}

}
