public class Special_Characters {
    public static void main(String[] args) {

        // Regex: [^a-zA-Z0-9] → not a letter or digit
       // String specialChars = input.replaceAll("[a-zA-Z0-9]", "");
        String sc="Hello@World%#2025!".replaceAll("[a-zA-Z0-9]","");

        System.out.println("Special characters found: " + sc);
    }
}
