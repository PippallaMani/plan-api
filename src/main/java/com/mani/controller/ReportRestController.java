package com.mani.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mani.request.SearchRequest;
import com.mani.response.SearchResponse;
import com.mani.service.ReportService;

@RestController
public class ReportRestController {
	@Autowired
	private ReportService service;

	@GetMapping("/plans")
	public ResponseEntity<List<String>> getPlanNames() {
		List<String> uniquePlanNames = service.getUniquePlanNames();

		return new ResponseEntity<>(uniquePlanNames, HttpStatus.OK);

	}

	@GetMapping("/statuses")
	public ResponseEntity<List<String>> getPlanStatus() {
		List<String> uniquePlanStatus = service.getUniquePlanStatus();
		return new ResponseEntity<>(uniquePlanStatus, HttpStatus.OK);
	}

	@PostMapping("/serches")
	public ResponseEntity<List<SearchResponse>> seach(@RequestBody SearchRequest request) {
		List<SearchResponse> response = service.search(request);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
