package ru.gb.novoseltsev.Exceptions;

import java.io.PrintStream;
import java.util.Arrays;
import java.util.Random;

public class TransformingSquareArray {

    public static void main(String[] args) throws TransformingRow, TransformingColumn {
        Random random = new Random(47);
        int[][] arr = new int[4][5];
        for(int i = 0; i < arr.length; i ++){
            for(int j = 0; j < arr[i].length; j ++){
                arr[i][j] = random.nextInt(1,10);
            }
        }
        for(int z = 0; z < arr.length; z++){
            System.out.println(Arrays.toString(arr[z]));
        }

        try {
            System.out.println(transformingSquareArray(arr));
        } catch (TransformingRow | TransformingColumn e){
            System.out.println(e.getMessage());;
        }
    }

    public static int transformingSquareArray(int[][] arr) throws TransformingRow, TransformingColumn {
        if(arr.length < 5){
            throw new TransformingRow(arr.length);
        }
        int sum = 0;
        for(int i = 0; i< arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                if(arr[i].length < 5){
                    throw new TransformingColumn(arr[i].length);
                }
                sum += arr[i][j];
            }
        }
        return sum;
    }

    public static class TransformingRow extends Exception{
        public TransformingRow(int i){
            super(String.format("Ожидание: массив с 5 строками \nРеальность: массив с %d строками", i));
        }
    }

    public static class TransformingColumn extends Exception{
        public TransformingColumn(int i){
            super(String.format("Ожидание: массив с 5 столбцами \nРеальность: массив с %d столбцами", i));
        }
    }
}
