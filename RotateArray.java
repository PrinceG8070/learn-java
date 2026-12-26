public class RotateArray {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50, 60, 70};
        int k = 3;

        int n = arr.length;
        k = k % n;

        for (int i = 0; i < k; i++) {

            // Save the last element
            int last = arr[n - 1];

            // Shift all elements one position to the right
            for (int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }

            // Put the last element at the beginning
            arr[0] = last;
        }

        System.out.println("Rotated Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}