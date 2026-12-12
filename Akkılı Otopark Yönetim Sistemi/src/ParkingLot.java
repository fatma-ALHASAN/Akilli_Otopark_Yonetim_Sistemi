import java.time.LocalDateTime;
import java.util.ArrayList;

public class ParkingLot {
    private int capacity;
    private ArrayList<ParkingRecord> activeRecords = new ArrayList<>();
    private ArrayList<ParkingRecord> completedRecords = new ArrayList<>();

    public ParkingLot(int capacity) {
        this.capacity = capacity;
    }

    public int availableSpaces() {
        return capacity - activeRecords.size();
    }

    public int getCapacity() { return capacity; }

    public ParkingRecord findActiveVehicle(String plate) {
        for (ParkingRecord r : activeRecords) {
            if (r.getVehicle().getPlate().equals(plate)) {
                return r;
            }
        }
        return null;
    }

    public String enterVehicle(String plate, int type, LocalDateTime entryTime) {
        if (availableSpaces() <= 0) {
            return "Uyarı: Otopark dolu.";
        }
        if (findActiveVehicle(plate) != null) {
            return "Uyarı: Bu plaka zaten otoparkta.";
        }
        activeRecords.add(new ParkingRecord(new Vehicle(plate, type), entryTime));
        return "Araç kaydedildi. Boş yer: " + availableSpaces();
    }

    public String exitVehicle(String plate, LocalDateTime exitTime) {
        ParkingRecord r = findActiveVehicle(plate);
        if (r == null) {
            return "Hata: Bu plaka otoparkta bulunamadı.";
        }
        r.setExitTime(exitTime);
        long minutes = r.durationMinutes();
        int fee = FeeCalculator.calculateFee(r.getVehicle().getType(), minutes);
        r.setFee(fee);
        activeRecords.remove(r);
        completedRecords.add(r);
        return "Plaka: " + plate + " | Kalış süresi: " + minutes
                + " dakika | Ücret: " + fee + " TL\nAraç çıkışı tamamlandı.";
    }

    public String listActiveVehicles() {
        if (activeRecords.isEmpty()) {
            return "Otoparkta araç yok.";
        }
        StringBuilder sb = new StringBuilder();
        for (ParkingRecord r : activeRecords) {
            sb.append(r.getVehicle().getPlate()).append(" - ")
              .append(r.getVehicle().getTypeName()).append(" - Giriş: ")
              .append(r.getEntryTime()).append("\n");
        }
        return sb.toString();
    }

    public String dailySummary() {
        int total = 0, cars = 0, motos = 0;
        for (ParkingRecord r : completedRecords) {
            total += r.getFee();
            if (r.getVehicle().getType() == 1) cars++; else motos++;
        }
        return "Çıkış yapan araç: " + completedRecords.size()
                + "\nToplam tahsilat: " + total + " TL"
                + "\nOtomobil: " + cars + " | Motosiklet: " + motos;
    }
}