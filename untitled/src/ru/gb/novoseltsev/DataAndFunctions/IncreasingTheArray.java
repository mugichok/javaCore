package ru.gb.novoseltsev.DataAndFunctions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IncreasingTheArray {
    public static void main(String[] args) {
        int[] arr = {1,3,42,4,5,6,2};
        arr = increasingPos1(arr,7,3);
        System.out.println(Arrays.toString(arr));

    }

    public static int[] increasing(int[] arr, int n){
        int[] arr1 = new int[arr.length+1];
        System.arraycopy(arr, 0, arr1, 0, arr.length);
        arr1[arr1.length-1] = n;
        return arr1;
    }

    public static int[] increasingPos(int[] arr, int n, int i){
        if(i > arr.length){
            return null;
        }
        int[] arr1 = new int[arr.length+1];
        System.arraycopy(arr, 0, arr1, 0, i-1);
        arr1[i-1] = n;
        System.arraycopy(arr, i-1, arr1, i, arr.length-i+1);
        return arr1;
    }

    // Решение циклом

    public static int[] increasing1(int[] arr, int n){
        int[] arr1 = new int[arr.length+1];
        arr1[arr1.length-1] = n;
        for(int i = 0; i < arr.length; i++){
            arr1[i] = arr[i];
        }
        return arr1;
    }

    public static int[] increasingPos1(int[] arr, int n, int pos){
        int[] arr1 = new int[arr.length+1];
        int j = 0;
        for(int i = 0; i < arr1.length; i++){
            if(i == pos-1){
                arr1[i] = n;
                continue;
            }
            arr1[i] = arr[j];
            j++;
        }
        return arr1;
    }
}
