import java.util.*;

public class A2_ArrayStatistics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        int min = arr[0];
        int secondLargest = 0;
        boolean hasSecondLargest = false;
        int even = 0;
        int odd = 0;
        int sum = 0;
        boolean sorted = true;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                secondLargest = max;
                hasSecondLargest = true;
                max = arr[i];
            } else if (arr[i] < max &&
                    (!hasSecondLargest || arr[i] > secondLargest)) {
                secondLargest = arr[i];
                hasSecondLargest = true;
            }

            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            sum += arr[i];

            if (i > 0 && arr[i] < arr[i - 1]) {
                sorted = false;
            }
        }

        double average = (double) sum / n;
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);

        if (hasSecondLargest) {
            System.out.println("Second Largest: " + secondLargest);
        } else {
            System.out.println("Second Largest: Not Available");
        }

        System.out.printf("Average: %.2f%n", average);
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);

        int left = 0;
        int right = n - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        System.out.print("Reversed: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
        System.out.println("Sorted Ascending: " + (sorted ? "Yes" : "No"));
    }
}
