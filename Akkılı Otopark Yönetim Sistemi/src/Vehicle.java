public class Vehicle {
    private String plate; 
    private int type;    

    public Vehicle(String plate, int type) {
        this.plate = plate;
        this.type = type;
    }

    public String getPlate() { return plate; }
    public int getType() { return type; }

    public String getTypeName() {
        return type == 1 ? "Otomobil" : "Motosiklet";
    }
}