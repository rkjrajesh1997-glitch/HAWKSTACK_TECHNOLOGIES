package com.main.controller;

import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.main.dto.DetailsRequest;
import com.main.service.DetailsService;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/details")
public class DetailsController {
	private final DetailsService detailsService;

	public DetailsController(DetailsService detailsService) {
		this.detailsService = detailsService;
	}

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> create(@RequestPart("request") String requestJson, @RequestPart("pdf") MultipartFile pdf,
			@RequestPart("video") MultipartFile video) throws IOException {

		ObjectMapper mapper = new ObjectMapper();
		DetailsRequest request = mapper.readValue(requestJson, DetailsRequest.class);

		return ResponseEntity.ok(detailsService.create(request, pdf, video));
	}

	@GetMapping
	public ResponseEntity<?> getAll() {
		return ResponseEntity.ok(detailsService.getAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id) {
		return ResponseEntity.ok(detailsService.getById(id));
	}
	@PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> update(@PathVariable Long id, @RequestPart("request") String requestJson,
			@RequestPart(value = "pdf", required = false) MultipartFile pdf,
			@RequestPart(value = "video", required = false) MultipartFile video) throws IOException {
		ObjectMapper mapper = new ObjectMapper();
		DetailsRequest request = mapper.readValue(requestJson, DetailsRequest.class);

		return ResponseEntity.ok(detailsService.update(id, request, pdf, video));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		detailsService.delete(id);
		return ResponseEntity.ok("Deleted Successfully");
	}
}
