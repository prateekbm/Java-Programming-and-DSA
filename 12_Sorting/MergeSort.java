
public class MergeSort {

    // Step 1: Divide the array
    static void mergeSort(int[] arr, int left, int right) {

        // Continue until only one element remains
        if (left < right) {

            // Find middle index
            int mid = (left + right) / 2;

            // Divide left half
            mergeSort(arr, left, mid);

            // Divide right half
            mergeSort(arr, mid + 1, right);

            // Merge both sorted halves
            merge(arr, left, mid, right);
        }
    }

    // Step 2: Merge two sorted halves
    static void merge(int[] arr, int left, int mid, int right) {

        // Calculate sizes of both halves
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temporary arrays
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy left half elements
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        // Copy right half elements
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        // Compare elements and put smaller one into original array
        while (i < n1 && j < n2) {

            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }

            k++;
        }

        // Copy remaining left elements
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // Copy remaining right elements
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {

        int[] arr = {8, 3, 5, 1};

        mergeSort(arr, 0, arr.length - 1);

        System.out.println("Sorted Array:");

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
