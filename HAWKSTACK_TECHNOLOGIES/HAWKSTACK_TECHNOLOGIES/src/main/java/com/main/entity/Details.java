package com.main.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "details")
public class Details {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message = "Name is required")
	@Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
	@Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Name can only contain letters and spaces")
	private String name;

	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String email;

	@NotBlank(message = "Country code is required")
	@Pattern(regexp = "^\\+[1-9]{1,3}$", message = "Invalid country code (example: +91)")
	private String countryCode;

	@NotBlank(message = "Phone number is required")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid phone number (must be 10 digits starting with 6-9)")
	private String phone;

	@NotBlank(message = "Address is required")
	@Size(min = 5, max = 255, message = "Address must be between 5 and 255 characters")
	@Pattern(regexp = "^[a-zA-Z0-9\\s,./#()\\-]{5,255}$", message = "Address contains invalid characters")
	private String address;
	private String pdfPath;
	private String videoPath;
	@Version
	private Long version;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPdfPath() {
		return pdfPath;
	}

	public void setPdfPath(String pdfPath) {
		this.pdfPath = pdfPath;
	}

	public String getVideoPath() {
		return videoPath;
	}

	public void setVideoPath(String videoPath) {
		this.videoPath = videoPath;
	}

	public Long getVersion() {
		return version;
	}

	public void setVersion(Long version) {
		this.version = version;
	}

	public Details(Long id, @NotBlank String name, @Email String email, String countryCode, String phone,
			String address, String pdfPath, String videoPath, Long version) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.countryCode = countryCode;
		this.phone = phone;
		this.address = address;
		this.pdfPath = pdfPath;
		this.videoPath = videoPath;
		this.version = version;
	}

	public Details() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Details [id=" + id + ", name=" + name + ", email=" + email + ", countryCode=" + countryCode + ", phone="
				+ phone + ", address=" + address + ", pdfPath=" + pdfPath + ", videoPath=" + videoPath + ", version="
				+ version + "]";
	}

}
