package com.app.model;

import com.app.constants.EndUserMessage;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId;

	@NotNull(message = EndUserMessage.NAME_NOT_BLANK)
	@NotBlank(message =  EndUserMessage.NAME_NOT_BLANK)
	private String name;

	@Column(unique = true) 
	@Email(message =  EndUserMessage.EMAIL_FORMAT)
	private String email;

	@NotBlank(message = EndUserMessage.PASSWORD_NOT_BLANK)
	private String password;

	@Pattern(regexp = "\\d{10}", message = EndUserMessage.MOBILE_NUM)
	private String mobileNo;

	@Column(unique = true) 
	@Pattern(regexp = "\\d{12}", message = EndUserMessage.AADHAR_NO )
	private String addharNumber;

	@Column(unique = true) 
	@Pattern(regexp = "[A-Z]{5}[0-9]{4}[A-Z]{1}", message = EndUserMessage.PAN_NO)
	private String pancardNumber;

	@NotNull(message = EndUserMessage.USER_ROLE_NOT_NULL )
	@Enumerated(EnumType.STRING)
	private UserRole roles;

}
