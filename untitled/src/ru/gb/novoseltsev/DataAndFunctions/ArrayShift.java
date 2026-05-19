package ru.gb.novoseltsev.DataAndFunctions;

import java.util.Arrays;

public class ArrayShift {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9, 10, 11,12,13,14,15};
        System.out.println(Arrays.toString(shift(arr,5)));
    }

    public static int[] shift(int[] arr, int n) {
        int[] arr1 = new int[arr.length];

        System.arraycopy(arr, 0, arr1, n, arr.length-n);
        System.arraycopy(arr, arr.length-n, arr1, 0, n);

        return arr1;
    }
}
