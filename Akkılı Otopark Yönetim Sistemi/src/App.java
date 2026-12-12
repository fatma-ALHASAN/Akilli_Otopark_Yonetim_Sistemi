import java.time.LocalDateTime;
import java.util.Scanner;

public class App {
    private static Scanner sc = new Scanner(System.in);


    private static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Hata: Lütfen sayı giriniz.");
            }
        }
    }

    private static String readPlate() {
        while (true) {
            System.out.print("Plaka: ");
            String plate = sc.nextLine().trim().toUpperCase();
            if (!plate.isEmpty()) return plate;
            System.out.println("Hata: Plaka boş olamaz.");
        }
    }

    private static void printMenu() {
        System.out.println("\n=== OTOPARK YÖNETİMİ ===");
        System.out.println("1- Araç Girişi  2- Araç Çıkışı  3- Aktif Araçlar");
        System.out.println("4- Doluluk  5- Günlük Rapor  0- Çıkış");
    }

    private static void runTests() {
        LocalDateTime base = LocalDateTime.of(2026, 11, 1, 10, 0);
        int[][] cases = { {1, 15, 0}, {1, 16, 60}, {1, 60, 60}, {1, 61, 85}, {2, 121, 60} };
        System.out.println("\n--- TEST SENARYOLARI ---");
        for (int[] c : cases) {
            ParkingLot lot = new ParkingLot(10);
            lot.enterVehicle("TEST", c[0], base);
            lot.exitVehicle("TEST", base.plusMinutes(c[1]));
            int actual = FeeCalculator.calculateFee(c[0], c[1]);
            System.out.println((c[0] == 1 ? "Otomobil" : "Motosiklet") + " " + c[1]
                    + " dk | Beklenen: " + c[2] + " TL | Gerçekleşen: " + actual + " TL | "
                    + (actual == c[2] ? "BAŞARILI" : "HATA"));
        }
    }

    public static void main(String[] args) {
        int capacity;
        do {
            capacity = readInt("Otopark kapasitesi (10-100): ");
            if (capacity < 10 || capacity > 100) {
                System.out.println("Hata: Kapasite 10 ile 100 arasında olmalıdır.");
            }
        } while (capacity < 10 || capacity > 100);

        ParkingLot lot = new ParkingLot(capacity);
        int choice = -1;

        while (choice != 0) {
            printMenu();
            choice = readInt("Seçim: ");

            switch (choice) {
                case 1:
                    String plate = readPlate();
                    int type;
                    do {
                        type = readInt("Tür (1: Otomobil, 2: Motosiklet): ");
                        if (type != 1 && type != 2) {
                            System.out.println("Hata: Geçersiz tür.");
                        }
                    } while (type != 1 && type != 2);
                    System.out.println(lot.enterVehicle(plate, type, LocalDateTime.now()));
                    break;
                case 2:
                    System.out.println(lot.exitVehicle(readPlate(), LocalDateTime.now()));
                    break;
                case 3:
                    System.out.println(lot.listActiveVehicles());
                    break;
                case 4:
                    int free = lot.availableSpaces();
                    System.out.println("Kapasite: " + lot.getCapacity()
                            + " | Dolu: " + (lot.getCapacity() - free) + " | Boş: " + free);
                    break;
                case 5:
                    System.out.println(lot.dailySummary());
                    break;
                case 9:
                    runTests();
                    break;
                case 0:
                    System.out.println("Çıkış yapılıyor...");
                    break;
                default:
                    System.out.println("Hata: Geçersiz menü seçimi.");
            }
        }
        sc.close();
    }
}