package Assignment_1;

import java.util.Arrays;
import java.util.Random;

public class ArrayAssignm {

    // Question 1: Clone an array
    public static int[] cloneArray(int[] arr) {
        if (arr == null) return null;
        return arr.clone();
    }

    //---------------//--------------//----------------//---------------//---------------//
    // Question 2: Remove a random element from an array :
    public static int[] removeRandomElement(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        Random rand = new Random();
        int indexToRemove = rand.nextInt(arr.length);
        return removeAtIndex(arr, indexToRemove);
    }

    //-------------------//-----------------//-------------------//-----------------//----------------//
    // Question 3: Remove a specific element  from an array (first occurrence):
    public static int[] removeSpecificElement(int[] arr, int target) {
        if (arr == null || arr.length == 0) return arr;
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }
        if (index == -1) return arr.clone();
        return removeAtIndex(arr, index);
    }

    //------------------//------------------//--------------------//------------------//-----------------//
    // Question 4: Reverse an array in place :
    public static void reverseArray(int[] arr) {
        if (arr == null) return;
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    private static int[] removeAtIndex(int[] arr, int index) {
        int[] result = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                result[j++] = arr[i];
            }
        }
        return result;
    }
}