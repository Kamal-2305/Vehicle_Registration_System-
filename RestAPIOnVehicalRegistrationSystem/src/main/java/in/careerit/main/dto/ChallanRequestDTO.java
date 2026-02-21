package in.careerit.main.dto;

public class ChallanRequestDTO {

    private String vehicleRegNumber;
    private String violationType;
    private double fineAmount;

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
}
