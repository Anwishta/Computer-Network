public class crc {
    static String xor(String a, String b) {
        StringBuilder result = new StringBuilder();
        for (int i = 1; i < b.length(); i++) {
            result.append(a.charAt(i) == b.charAt(i) ? '0' : '1');
        }
        return result.toString();
    }
    static String mod2Division(String dividend, String divisor) {
        int pick = divisor.length();
        String tmp = dividend.substring(0, pick);

        while (pick < dividend.length()) {
            if (tmp.charAt(0) == '1') {
                tmp = xor(divisor, tmp) + dividend.charAt(pick);
            } else {
                tmp = xor("0".repeat(pick), tmp) + dividend.charAt(pick);
            }
            pick++;
        }
        if (tmp.charAt(0) == '1') {
            tmp = xor(divisor, tmp);
        } else {
            tmp = xor("0".repeat(pick), tmp);
        }
        return tmp;
    }
    public static void main(String[] args) {
        String data = "1100";
        String generator = "1011";
        String appendedData = data + "000";
        String remainder = mod2Division(appendedData, generator);
        String transmittedCode = data + remainder;
        System.out.println("Sender Side:");
        System.out.println("Original Data: " + data);
        System.out.println("CRC Remainder: " + remainder);
        System.out.println("Transmitted Codeword: " + transmittedCode);
        String receivedCodeword = transmittedCode; // simulate correct transmission
        String receiverRemainder = mod2Division(receivedCodeword, generator);
        boolean errorDetected = !receiverRemainder.contains("1");
        System.out.println("\nReceiver Side:");
        System.out.println("Received Codeword: " + receivedCodeword);
        System.out.println("Remainder After Division: " + receiverRemainder);
        if (errorDetected) {
            System.out.println(" No Error Detected in Received Data.");
        } else {
            System.out.println(" Error Detected in Received Data!");
        }
    }
}
