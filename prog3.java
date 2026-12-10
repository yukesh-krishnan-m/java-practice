import java.util.Arrays;
import java.util.Scanner;

public class prog3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Read array size and elements
        System.out.print("How many numbers? ");
        int size = sc.nextInt();

        int[] numbers = new int[size];
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

        // 2. Call helper methods
        int maxVal = findMax(numbers);
        reverseArray(numbers);

        // 3. Print results
        System.out.println("\nLargest number: " + maxVal);
        System.out.println("Reversed array: " + Arrays.toString(numbers));

        sc.close();
    }

    // Method to find the maximum element
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    // Method to reverse the array in-place using two pointers
    public static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
