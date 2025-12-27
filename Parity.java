import java.util.Scanner;
public class Parity {
    static int calculateParity(String binary) {
        int count = 0;
        for (char bit : binary.toCharArray()) {
            if (bit == '1') {
                count++;
            }
        }
        return count % 2; 
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binaryInput = scanner.nextLine();
        int parityBit = calculateParity(binaryInput); 
        String transmittedData = binaryInput + parityBit; 
        System.out.println("Transmitted data with parity bit: " + transmittedData);

        System.out.print("Enter received binary data: ");
        String receivedData = scanner.nextLine();
        String receivedBinary = receivedData.substring(0, receivedData.length() - 1);
        int receivedParityBit = Character.getNumericValue(receivedData.charAt(receivedData.length() - 1));
        int calculatedParity = calculateParity(receivedBinary);
        if (calculatedParity == receivedParityBit) {
            System.out.println("No error detected in the received data.");
        } else {
            System.out.println("Error detected in the received data.");
        }
        scanner.close();
    }
}
