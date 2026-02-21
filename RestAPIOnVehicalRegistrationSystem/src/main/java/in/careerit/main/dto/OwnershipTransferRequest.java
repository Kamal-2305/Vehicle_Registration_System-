package in.careerit.main.dto;

public class OwnershipTransferRequest {

    private String registrationNumber;
    private Long newOwnerId;
	public String getRegistrationNumber() {
		return registrationNumber;
	}
	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}
	public Long getNewOwnerId() {
		return newOwnerId;
	}
	public void setNewOwnerId(Long newOwnerId) {
		this.newOwnerId = newOwnerId;
	}   
}
