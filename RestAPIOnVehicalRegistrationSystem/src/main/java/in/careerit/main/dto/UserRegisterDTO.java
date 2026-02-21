package in.careerit.main.dto;

import in.careerit.main.entities.Role;
import jakarta.validation.constraints.NotBlank;

public class UserRegisterDTO {
	@NotBlank
	private String userName;
	@NotBlank
	private String password;
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	private Role role;
}
