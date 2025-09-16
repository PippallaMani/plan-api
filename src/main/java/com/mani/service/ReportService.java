package com.mani.service;

import java.util.List;

import org.springframework.http.HttpStatus;

import com.mani.request.SearchRequest;
import com.mani.response.SearchResponse;

import jakarta.servlet.http.HttpServletResponse;

public interface ReportService {
	public List<String> getUniquePlanNames();

	public List<String> getUniquePlanStatus();

	public List<SearchResponse> search(SearchRequest request);

//	public void generateExcel(HttpServletResponse response);
//	public HttpServletResponse generateExcel();

//	public void generatePdf(HttpServletResponse response);

}
