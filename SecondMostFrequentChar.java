import java.util.HashMap;
import java.util.Map;

public class SecondMostFrequentChar {
    public static char findSecondMostFrequentChar(String str) {
        Map<Character, Integer> charFrequency = new HashMap<>();

        // Count the frequency of each character
        for (char c : str.toCharArray()) {
            charFrequency.put(c, charFrequency.getOrDefault(c, 0) + 1);
        }

        // Find the maximum frequency
        int maxFrequency = 0;
        for (int frequency : charFrequency.values()) {
            if (frequency > maxFrequency) {
                maxFrequency = frequency;
            }
        }

        // Find the second maximum frequency
        int secondMaxFrequency = 0;
        for (int frequency : charFrequency.values()) {
            if (frequency > secondMaxFrequency && frequency!= maxFrequency) {
                secondMaxFrequency = frequency;
            }
        }

        // Find the character with the second maximum frequency
        char secondMostFrequentChar = '\0';
        for (Map.Entry<Character, Integer> entry : charFrequency.entrySet()) {
            if (entry.getValue() == secondMaxFrequency) {
                secondMostFrequentChar = entry.getKey();
                break;
            }
        }

        return secondMostFrequentChar;
    }

    public static void main(String[] args) {
        String str = "hello world";
        char secondMostFrequentChar = findSecondMostFrequentChar(str);
        System.out.println("Second most frequent character: " + secondMostFrequentChar);
    }
}