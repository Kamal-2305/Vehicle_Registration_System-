package in.careerit.main.dto;

import java.time.LocalDate;

public class OwnershipHistoryResponse {

    private Long ownershipId;
    private String ownerName;
    private String ownerAadhar;
    private LocalDate fromDate;
    private LocalDate toDate;
    private boolean active;
	public Long getOwnershipId() {
		return ownershipId;
	}
	public void setOwnershipId(Long ownershipId) {
		this.ownershipId = ownershipId;
	}
	public String getOwnerName() {
		return ownerName;
	}
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	public String getOwnerAadhar() {
		return ownerAadhar;
	}
	public void setOwnerAadhar(String ownerAadhar) {
		this.ownerAadhar = ownerAadhar;
	}
	public LocalDate getFromDate() {
		return fromDate;
	}
	public void setFromDate(LocalDate fromDate) {
		this.fromDate = fromDate;
	}
	public LocalDate getToDate() {
		return toDate;
	}
	public void setToDate(LocalDate toDate) {
		this.toDate = toDate;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
}
