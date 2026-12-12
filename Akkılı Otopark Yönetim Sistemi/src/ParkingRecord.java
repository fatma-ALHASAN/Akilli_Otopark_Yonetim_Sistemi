import java.time.Duration;
import java.time.LocalDateTime;

public class ParkingRecord {
    private Vehicle vehicle;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime; 
    private int fee;

    public ParkingRecord(Vehicle vehicle, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.entryTime = entryTime;
        this.exitTime = null;
    }

    public long durationMinutes() {
        LocalDateTime end = (exitTime == null) ? LocalDateTime.now() : exitTime;
        long minutes = Duration.between(entryTime, end).toMinutes();
        return Math.max(minutes, 0);
    }

    public boolean isActive() { return exitTime == null; }

    public Vehicle getVehicle() { return vehicle; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public int getFee() { return fee; }
    public void setExitTime(LocalDateTime exitTime) { this.exitTime = exitTime; }
    public void setFee(int fee) { this.fee = fee; }
}