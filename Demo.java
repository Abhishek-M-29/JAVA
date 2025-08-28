public class Demo {
    // Insert an element at a specific index
    public static int[] insertAtIndex(int[] arr, int index, int element) {
        int[] newArr = new int[arr.length + 1];
        for (int i = 0, j = 0; i < newArr.length; i++) {
            if (i == index) {
                newArr[i] = element;
            } else {
                newArr[i] = arr[j++];
            }
        }
        return newArr;
    }

    // Delete an element at a specific index
    public static int[] deleteAtIndex(int[] arr, int index) {
        int[] newArr = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                newArr[j++] = arr[i];
            }
        }
        return newArr;
    }

    // Utility to print array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.print("Original array: ");
        printArray(arr);

        // Insert 99 at index 2
        arr = insertAtIndex(arr, 2, 99);
        System.out.print("After insertion at index 2: ");
        printArray(arr);

        // Delete element at index 3
        arr = deleteAtIndex(arr, 3);
        System.out.print("After deletion at index 3: ");
        printArray(arr);
    }
}
