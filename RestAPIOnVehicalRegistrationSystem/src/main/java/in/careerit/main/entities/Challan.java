package in.careerit.main.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "challans")
public class Challan {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long challanId;
	
	@Column(nullable = false)
	private String vehicleRegNumber;
	
	private String violationType;
	
	private double fineAmount;
	
	private boolean paid;
	
	private LocalDate challanDate;
	
	public Long getChallanId() {
		return challanId;
	}
	public void setChallanId(Long challanId) {
		this.challanId = challanId;
	}
	public String getVehicleRegNumber() {
		return vehicleRegNumber;
	}
	public void setVehicleRegNumber(String vehicleRegNumber) {
		this.vehicleRegNumber = vehicleRegNumber;
	}
	public String getViolationType() {
		return violationType;
	}
	public void setViolationType(String violationType) {
		this.violationType = violationType;
	}
	public double getFineAmount() {
		return fineAmount;
	}
	public void setFineAmount(double fineAmount) {
		this.fineAmount = fineAmount;
	}
	public boolean isPaid() {
		return paid;
	}
	public void setPaid(boolean paid) {
		this.paid = paid;
	}
	public LocalDate getChallanDate() {
		return challanDate;
	}
	public void setChallanDate(LocalDate challanDate) {
		this.challanDate = challanDate;
	}
}
