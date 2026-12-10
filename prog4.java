import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class prog4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Read input string
        System.out.print("Enter a word: ");
        String word = sc.nextLine().toLowerCase();

        // 2. Count character frequency using HashMap
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char ch : word.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
            }
        }

        // 3. Print character frequencies
        System.out.println("\nCharacter Frequencies:");
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        sc.close();
    }
}

