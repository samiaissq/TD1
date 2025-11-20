package EX5;

public class TestTemperature {
    public static void main(String[] args) {
        // Test 1: Température valide
        System.out.println("=== Test 1: Température valide ===");
        Temperature temp1 = new Temperature(25.5);
        System.out.println("Température créée : " + temp1.getValue() + "°C");
        
        // Test 2: Température invalide (inférieure à -273.15)
        System.out.println("\n=== Test 2: Température invalide ===");
        Temperature temp2 = new Temperature(-300.0);
        System.out.println("Température créée : " + temp2.getValue() + "°C");
    }
}