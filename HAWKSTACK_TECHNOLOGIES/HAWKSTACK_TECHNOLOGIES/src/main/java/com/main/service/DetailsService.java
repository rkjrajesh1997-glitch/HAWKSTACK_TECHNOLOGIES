package com.main.service;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.main.dto.DetailsRequest;
import com.main.entity.Details;
import com.main.exception.BusinessException;
import com.main.exception.ResourceNotFoundException;
import com.main.repository.DetailsRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class DetailsService {

	private final DetailsRepository repository;

	public DetailsService(DetailsRepository repository) {
		this.repository = repository;
	}

	public Details create(DetailsRequest request, MultipartFile pdf, MultipartFile video) throws IOException {
		validatePdf(pdf);
		validateVideo(video);
		String pdfPath = saveFile(pdf);
		String videoPath = saveFile(video);
		Details details = new Details();
		details.setName(request.getName());
		details.setEmail(request.getEmail());
		details.setCountryCode(request.getCountryCode());
		details.setPhone(request.getPhone());
		details.setAddress(request.getAddress());
		details.setPdfPath(pdfPath);
		details.setVideoPath(videoPath);
		return repository.save(details);
	}

	public List<Details> getAll() {
		return repository.findAll();
	}

	public Details getById(Long id) {
		return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Details not found"));
	}

	public void delete(Long id)
	{
		Details entity = repository.findById(id)
		        .orElseThrow(() -> new ResourceNotFoundException("Id not found"));
		repository.delete(entity);
		repository.deleteById(id);
	}

	private void validatePdf(MultipartFile file) {

		if (!file.getContentType().equals("application/pdf")) {
			throw new BusinessException("Only PDF allowed");
		}
	}

	private void validateVideo(MultipartFile file) {
		List<String> allowed = List.of("video/mp4", "video/mkv");
		if (!allowed.contains(file.getContentType())) {
			throw new BusinessException("Invalid video format");
		}
	}

	public String saveFile(MultipartFile file) throws IOException {

		String uploadDir = System.getProperty("user.dir") + "/uploads/";

		File dir = new File(uploadDir);
		if (!dir.exists()) {
			dir.mkdirs();
		}

		String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

		String filePath = uploadDir + fileName;

		file.transferTo(new File(filePath));

		return filePath;
	}

	public Details update(Long id, DetailsRequest request, MultipartFile pdf, MultipartFile video) throws IOException {

		Details entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Record not found"));

// update normal fields
		entity.setName(request.getName());
		entity.setEmail(request.getEmail());
		entity.setPhone(request.getPhone());
		entity.setCountryCode(request.getCountryCode());
		entity.setAddress(request.getAddress());

// update PDF if sent
		if (pdf != null && !pdf.isEmpty()) {

			validatePdf(pdf);

			String pdfPath = saveFile(pdf);
			entity.setPdfPath(pdfPath);
		}

// update video if sent
		if (video != null && !video.isEmpty()) {

			validateVideo(video);

			String videoPath = saveFile(video);
			entity.setVideoPath(videoPath);
		}

		return repository.save(entity);
	}

}