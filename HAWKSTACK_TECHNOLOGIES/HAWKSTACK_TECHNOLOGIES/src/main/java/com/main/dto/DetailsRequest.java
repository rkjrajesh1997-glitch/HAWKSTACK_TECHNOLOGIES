package com.main.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class DetailsRequest {
	@NotBlank (message = "Name is required")
	@Size(min = 3, max = 50)
	private String name;
	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String email;
	@Pattern(regexp = "^\\+[1-9]{1,3}$")
	private String countryCode;
	@Pattern(regexp = "^[0-9]{10}$",
			 message = "Phone number Most have 10 number")
	private String phone;
	@NotBlank
	@Pattern(
		    regexp = "^[a-zA-Z0-9\\s,./#()\\-]{5,500}$",
		    message = "Not used special allowed special characters in address"
		)
	private String address;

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

}
