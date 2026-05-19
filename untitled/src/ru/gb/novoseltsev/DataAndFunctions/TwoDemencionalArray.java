package ru.gb.novoseltsev.DataAndFunctions;

import java.util.Arrays;

public class TwoDemencionalArray {
    public static void main(String[] args) {
        int[][] array = twoDemencionalArray(20);
        for(int i = 0; i < 20; i++){
            System.out.println(Arrays.toString(array[i]));
        }

    }

    public static int[][] twoDemencionalArray(int length){
        int[][] array = new int[length][length];

        for(int i = 0; i < length; i++){
            for(int j = 0; j < length; j++){
                if(i == j || j == length -i-1){
                    array[i][j] = 1;
                }
            }
        }
        return array;
    }
}
