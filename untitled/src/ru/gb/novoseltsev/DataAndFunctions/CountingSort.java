package ru.gb.novoseltsev.DataAndFunctions;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public class CountingSort {
    public static void main(String[] args) {
        int[] arr = {1,2,1,1,4,5,2,4,5,5,5,7,8,5,7,7,2,4};
        System.out.println(Arrays.toString(countingSort(arr)));

    }

    public static int[] countingSort(int[] arr){
        TreeMap<Integer, Integer> map = new TreeMap<>();
        int[] arr1 = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i], 0);
            }
            map.put(arr[i], map.get(arr[i])+1);
        }

        int j = 0;
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
//            while(entry.getValue() > 0){
//                arr1[j] = entry.getKey();
//                map.put(entry.getKey(), entry.getValue()-1);
//                j++;
//            }
            for(int i = 0; i < entry.getValue(); i++){
                arr1[j++] = entry.getKey();
            }
        }
        return arr1;
    }
}
