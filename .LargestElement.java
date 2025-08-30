public class LargestElement {
    public static int largest(int[] arr) {
        int largest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) largest = arr[i];
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 5, 7, 30};
        System.out.println("Largest: " + largest(arr));
    }
}
